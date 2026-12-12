package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AirplanemodeActive
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Backpack
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.BakeryDining
import androidx.compose.material.icons.rounded.BeachAccess
import androidx.compose.material.icons.rounded.Bed
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Chair
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.ConfirmationNumber
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Diversity3
import androidx.compose.material.icons.rounded.DoorFront
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationCity
import androidx.compose.material.icons.rounded.Luggage
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.NightlightRound
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.PhoneIphone
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.SentimentSatisfiedAlt
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Train
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Wallet
import androidx.compose.material.icons.rounded.Watch
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.VisualCategory
import com.example.domain.model.WorldCoverArt
import com.example.ui.theme.DimoCyan
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoGold
import com.example.ui.theme.DimoPrimaryGradient
import com.example.ui.theme.DimoPrimaryPurple
import com.example.ui.theme.DimoSecondaryLavender
import com.example.ui.theme.DimoSuccess
import com.example.ui.theme.DimoWarning
import com.example.ui.theme.DimoWhite
import com.example.ui.theme.PlusJakartaFontFamily

@Composable
fun DimoLogoBadge(
    modifier: Modifier = Modifier,
    size: Dp = 92.dp,
    animated: Boolean = true
) {
    val infiniteTransition = rememberInfiniteTransition(label = "logo_glow")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val scale = if (animated) pulse else 1f

    Box(
        modifier = modifier.size(size * 1.25f),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        DimoElectricBlue.copy(alpha = 0.42f),
                        DimoPrimaryPurple.copy(alpha = 0.22f),
                        Color.Transparent
                    )
                ),
                radius = (this.size.minDimension / 2f) * scale
            )
        }
        Image(
            painter = painterResource(id = R.drawable.dimo_launcher_icon_1797070649819),
            contentDescription = "لوگوی DIMO Learning",
            modifier = Modifier
                .size(size)
                .clip(RoundedCornerShape(size * 0.28f))
                .border(
                    width = 2.dp,
                    brush = DimoPrimaryGradient,
                    shape = RoundedCornerShape(size * 0.28f)
                ),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun DimoMascotAvatar(
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    floatAnimate: Boolean = true
) {
    val transition = rememberInfiniteTransition(label = "mascot_float")
    val offsetY by transition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    Box(
        modifier = modifier
            .offset(y = if (floatAnimate) offsetY.dp else 0.dp)
            .size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        DimoPrimaryPurple.copy(alpha = 0.38f),
                        DimoElectricBlue.copy(alpha = 0.16f),
                        Color.Transparent
                    )
                )
            )
        }
        Image(
            painter = painterResource(id = R.drawable.img_dimo_mascot_1797070669604),
            contentDescription = "دیمو، هم‌سفر هوشمند یادگیری",
            modifier = Modifier
                .size(size * 0.88f)
                .clip(CircleShape)
                .border(2.dp, DimoPrimaryGradient, CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun DimoGradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = "dimo_gradient_button",
    leadingIcon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .height(54.dp)
            .testTag(testTag)
            .shadow(
                elevation = if (enabled) 10.dp else 0.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = DimoElectricBlue,
                spotColor = DimoPrimaryPurple
            ),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = if (enabled) DimoPrimaryGradient else Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.colorScheme.surfaceVariant
                        )
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (leadingIcon != null) {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = null,
                        tint = DimoWhite,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (enabled) DimoWhite else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun DimoGradientProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 10.dp,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = spring(stiffness = 300f),
        label = "progress_bar"
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(CircleShape)
            .background(trackColor)
    ) {
        if (animatedProgress > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .height(height)
                    .clip(CircleShape)
                    .background(DimoPrimaryGradient)
            )
        }
    }
}

@Composable
fun DimoStatPill(
    icon: ImageVector,
    valueText: String,
    labelText: String,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = labelText,
                    tint = tint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = valueText,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = labelText,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun WorldCoverBannerImage(
    coverArt: WorldCoverArt,
    modifier: Modifier = Modifier
) {
    val resId = when (coverArt) {
        WorldCoverArt.COSMOS -> R.drawable.img_hero_cosmos_1797070669785
        WorldCoverArt.EVERYDAY -> R.drawable.img_world_everyday_1797070670258
        WorldCoverArt.TRAVEL -> R.drawable.img_world_travel_1797070666568
    }
    Image(
        painter = painterResource(id = resId),
        contentDescription = "تصویر پس‌زمینه جهان یادگیری",
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}

@Composable
fun VisualWordIllustrationCard(
    iconKey: String,
    category: VisualCategory,
    subtitleFa: String,
    modifier: Modifier = Modifier
) {
    val icon = mapVisualIcon(iconKey, category)
    val accent = when (category) {
        VisualCategory.GREETING -> DimoElectricBlue
        VisualCategory.PEOPLE -> DimoSecondaryLavender
        VisualCategory.HOME -> DimoCyan
        VisualCategory.FOOD -> DimoWarning
        VisualCategory.COLOR_OBJECT -> DimoPrimaryPurple
        VisualCategory.TIME_NUMBER -> DimoGold
        VisualCategory.CITY_PLACE -> DimoElectricBlue
        VisualCategory.TRAVEL -> DimoCyan
        VisualCategory.SHOPPING -> DimoSecondaryLavender
        VisualCategory.EMOTION -> Color(0xFFEC4899)
        VisualCategory.SCHOOL -> DimoElectricBlue
        VisualCategory.WORK -> DimoPrimaryPurple
        VisualCategory.NATURE -> DimoSuccess
        VisualCategory.SPORT -> DimoWarning
        VisualCategory.COMMUNICATION -> DimoCyan
        VisualCategory.GRAMMAR -> DimoSecondaryLavender
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp, horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(136.dp)) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.34f),
                            DimoPrimaryPurple.copy(alpha = 0.14f),
                            Color.Transparent
                        )
                    ),
                    center = Offset(size.width / 2f, size.height / 2f)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(86.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(accent.copy(alpha = 0.28f), DimoPrimaryPurple.copy(alpha = 0.24f))
                            )
                        )
                        .border(1.5.dp, accent.copy(alpha = 0.6f), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = subtitleFa,
                        tint = DimoWhite,
                        modifier = Modifier.size(46.dp)
                    )
                }
                if (subtitleFa.isNotBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = subtitleFa,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun EnglishWordText(
    text: String,
    modifier: Modifier = Modifier,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.headlineMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        modifier = modifier,
        style = style.copy(fontFamily = PlusJakartaFontFamily),
        color = color,
        textAlign = textAlign
    )
}

@Composable
fun AvatarBadge(
    avatarIndex: Int,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    val gradients = listOf(
        listOf(DimoElectricBlue, DimoPrimaryPurple),
        listOf(Color(0xFF06B6D4), Color(0xFF2878FF)),
        listOf(Color(0xFF7138F5), Color(0xFFEC4899)),
        listOf(Color(0xFF10B981), Color(0xFF2878FF)),
        listOf(Color(0xFFF59E0B), Color(0xFF7138F5)),
        listOf(Color(0xFFA78BFA), Color(0xFF22D3EE))
    )
    val icons = listOf(
        Icons.Rounded.AutoAwesome,
        Icons.Rounded.School,
        Icons.Rounded.Explore,
        Icons.Rounded.Bolt,
        Icons.Rounded.Star,
        Icons.Rounded.EmojiEvents
    )
    val idx = avatarIndex.coerceIn(0, gradients.lastIndex)
    val clickModifier = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.linearGradient(gradients[idx]))
            .border(
                width = if (selected) 3.dp else 1.5.dp,
                color = if (selected) DimoWhite else DimoWhite.copy(alpha = 0.3f),
                shape = CircleShape
            )
            .then(clickModifier),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icons[idx],
            contentDescription = "آواتار کاربر",
            tint = DimoWhite,
            modifier = Modifier.size(size * 0.52f)
        )
    }
}

fun mapVisualIcon(key: String, category: VisualCategory): ImageVector = when (key) {
    "wave" -> Icons.Rounded.WavingHand
    "check" -> Icons.Rounded.CheckCircle
    "sparkles" -> Icons.Rounded.AutoAwesome
    "water" -> Icons.Rounded.WaterDrop
    "book" -> Icons.AutoMirrored.Rounded.MenuBook
    "badge" -> Icons.Rounded.Badge
    "people" -> Icons.Rounded.Diversity3
    "lightbulb" -> Icons.Rounded.Lightbulb
    "sun", "sunrise" -> Icons.Rounded.WbSunny
    "moon" -> Icons.Rounded.NightlightRound
    "heart" -> Icons.Rounded.Favorite
    "smile", "sentiment" -> Icons.Rounded.SentimentSatisfiedAlt
    "home" -> Icons.Rounded.Home
    "handshake" -> Icons.Rounded.Handshake
    "calendar" -> Icons.Rounded.CalendarMonth
    "clock", "alarm" -> Icons.Rounded.Schedule
    "help" -> Icons.Rounded.HelpOutline
    "family" -> Icons.Rounded.FamilyRestroom
    "person", "child" -> Icons.Rounded.Person
    "bed" -> Icons.Rounded.Bed
    "kitchen" -> Icons.Rounded.Kitchen
    "door" -> Icons.Rounded.DoorFront
    "chair", "table" -> Icons.Rounded.Chair
    "key" -> Icons.Rounded.Key
    "eco" -> Icons.Rounded.Park
    "bakery" -> Icons.Rounded.BakeryDining
    "coffee", "tea" -> Icons.Rounded.Coffee
    "apple", "restaurant" -> Icons.Rounded.Restaurant
    "cake" -> Icons.Rounded.Cake
    "palette" -> Icons.Rounded.Palette
    "phone" -> Icons.Rounded.PhoneIphone
    "bag" -> Icons.Rounded.Backpack
    "watch" -> Icons.Rounded.Watch
    "camera" -> Icons.Rounded.CameraAlt
    "umbrella" -> Icons.Rounded.BeachAccess
    "city" -> Icons.Rounded.LocationCity
    "map" -> Icons.Rounded.Map
    "hospital" -> Icons.Rounded.LocalHospital
    "train" -> Icons.Rounded.Train
    "park" -> Icons.Rounded.Park
    "direction" -> Icons.Rounded.Directions
    "flight" -> Icons.Rounded.AirplanemodeActive
    "ticket" -> Icons.Rounded.ConfirmationNumber
    "hotel" -> Icons.Rounded.Hotel
    "luggage" -> Icons.Rounded.Luggage
    "compass" -> Icons.Rounded.Explore
    "shop" -> Icons.Rounded.Storefront
    "tag", "percent" -> Icons.Rounded.Percent
    "receipt" -> Icons.Rounded.ReceiptLong
    "wallet", "card" -> Icons.Rounded.Wallet
    "cart" -> Icons.Rounded.ShoppingCart
    "shield" -> Icons.Rounded.Shield
    "trophy" -> Icons.Rounded.EmojiEvents
    "verified" -> Icons.Rounded.Verified
    "star" -> Icons.Rounded.Star
    "school" -> Icons.Rounded.School
    "quiz" -> Icons.Rounded.Quiz
    "science" -> Icons.Rounded.Science
    "history" -> Icons.Rounded.History
    "work", "building" -> Icons.Rounded.Work
    "code" -> Icons.Rounded.Code
    "flag" -> Icons.Rounded.Flag
    "landscape" -> Icons.Rounded.Landscape
    "bird", "pets" -> Icons.Rounded.Pets
    "globe" -> Icons.Rounded.Public
    "sports", "run" -> Icons.Rounded.SportsSoccer
    "music" -> Icons.Rounded.MusicNote
    "movie" -> Icons.Rounded.Movie
    "gamepad" -> Icons.Rounded.SportsEsports
    "fitness" -> Icons.Rounded.FitnessCenter
    "bolt" -> Icons.Rounded.Bolt
    "chat", "forum", "reply" -> Icons.Rounded.Forum
    "headphones" -> Icons.Rounded.Headphones
    "mic" -> Icons.Rounded.Mic
    "shipping" -> Icons.Rounded.LocalShipping
    "grammar" -> Icons.Rounded.Translate
    else -> when (category) {
        VisualCategory.FOOD -> Icons.Rounded.Restaurant
        VisualCategory.TRAVEL -> Icons.Rounded.AirplanemodeActive
        VisualCategory.SHOPPING -> Icons.Rounded.ShoppingBag
        VisualCategory.SCHOOL -> Icons.Rounded.School
        VisualCategory.WORK -> Icons.Rounded.Work
        VisualCategory.NATURE -> Icons.Rounded.Landscape
        else -> Icons.Rounded.AutoAwesome
    }
}
