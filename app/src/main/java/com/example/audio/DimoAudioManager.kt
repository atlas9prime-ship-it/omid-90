package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

class DimoAudioManager(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var currentLocale: Locale = Locale.US
    private var currentRate: Float = 0.92f

    @Volatile
    var soundEnabled: Boolean = true

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext, this)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsReady = true
            tts?.setSpeechRate(currentRate)
            applyLocale(currentLocale)
        }
    }

    fun updateSettings(soundEnabled: Boolean, speechRate: Float, locale: Locale) {
        this.soundEnabled = soundEnabled
        this.currentRate = speechRate.coerceIn(0.6f, 1.3f)
        tts?.setSpeechRate(this.currentRate)
        if (locale != currentLocale) {
            currentLocale = locale
            if (isTtsReady) applyLocale(locale)
        }
    }

    private fun applyLocale(locale: Locale) {
        runCatching {
            val result = tts?.setLanguage(locale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.US)
            }
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        if (!isTtsReady || text.isBlank()) return
        runCatching {
            tts?.setSpeechRate(if (slow) (currentRate * 0.72f).coerceAtLeast(0.55f) else currentRate)
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "dimo_tts_${System.nanoTime()}")
        }
    }

    fun playTap() {
        if (!soundEnabled) return
        playChime(frequencies = listOf(660.0), noteMs = 35, gain = 0.14)
    }

    fun playCorrect() {
        if (!soundEnabled) return
        playChime(frequencies = listOf(523.25, 659.25, 783.99), noteMs = 75, gain = 0.24)
    }

    fun playIncorrect() {
        if (!soundEnabled) return
        playChime(frequencies = listOf(280.0, 220.0), noteMs = 110, gain = 0.22)
    }

    fun playCelebration() {
        if (!soundEnabled) return
        playChime(frequencies = listOf(523.25, 659.25, 783.99, 1046.5), noteMs = 95, gain = 0.26)
    }

    private fun playChime(frequencies: List<Double>, noteMs: Int, gain: Double) {
        scope.launch {
            runCatching {
                val sampleRate = 22050
                val samplesPerNote = (sampleRate * noteMs) / 1000
                val totalSamples = samplesPerNote * frequencies.size
                val buffer = ShortArray(totalSamples)

                frequencies.forEachIndexed { noteIndex, freq ->
                    val offset = noteIndex * samplesPerNote
                    for (i in 0 until samplesPerNote) {
                        val t = i.toDouble() / sampleRate
                        val envelope = exp(-4.2 * (i.toDouble() / samplesPerNote))
                        val sample = sin(2.0 * PI * freq * t) * envelope * gain
                        buffer[offset + i] = (sample * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }

                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                )
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(maxOf(minBuf, buffer.size * 2))
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                Thread.sleep((noteMs * frequencies.size + 60).toLong())
                track.stop()
                track.release()
            }
        }
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
    }
}
