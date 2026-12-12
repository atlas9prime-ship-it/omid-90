package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.FirstLaunchIntroScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningPathScreen
import com.example.ui.screens.LessonPlayerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReturningSplashScreen
import com.example.ui.screens.VocabNotebookScreen
import com.example.ui.theme.DimoElectricBlue
import com.example.ui.theme.DimoTheme
import kotlinx.coroutines.delay

private enum class DimoTab(
    val route: String,
    val labelFa: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("home", "خانه", Icons.Rounded.Home, Icons.Outlined.Home),
    PATH("path", "مسیر یادگیری", Icons.Rounded.Map, Icons.Outlined.Map),
    REVIEW("review", "مرور لغات", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    ACHIEVEMENTS("achievements", "دستاوردها", Icons.Rounded.EmojiEvents, Icons.Outlined.EmojiEvents),
    PROFILE("profile", "پروفایل", Icons.Rounded.Person, Icons.Outlined.Person)
}

@Composable
fun DimoApp(viewModel: DimoViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lessonSession by viewModel.lessonSession.collectAsStateWithLifecycle()

    var splashElapsed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(900)
        splashElapsed = true
    }

    DimoTheme(darkTheme = if (uiState.isLoaded) uiState.prefs.isDarkTheme else true) {
        when {
            !uiState.isLoaded -> ReturningSplashScreen()
            !uiState.prefs.hasCompletedIntro -> FirstLaunchIntroScreen(
                onFinishIntro = { lang, level, startImmediately ->
                    viewModel.completeFirstLaunchSetup(lang, level, startImmediately)
                }
            )
            !splashElapsed -> ReturningSplashScreen()
            lessonSession.isActive -> {
                val savedIds = uiState.vocabProgress.filter { it.isSaved }.map { it.vocabId }.toSet()
                LessonPlayerScreen(
                    session = lessonSession,
                    savedVocabIds = savedIds,
                    onSpeak = { text, slow -> viewModel.audioManager.speak(text, slow) },
                    onTapSound = { viewModel.audioManager.playTap() },
                    onToggleSaveVocab = { viewModel.toggleVocabSaved(it) },
                    onSubmitAnswer = { correct, ans -> viewModel.submitExerciseResult(correct, ans) },
                    onAdvance = { viewModel.advanceExercise() },
                    onClose = { viewModel.closeLessonSession() }
                )
            }
            else -> MainDashboardShell(viewModel = viewModel, uiState = uiState)
        }
    }
}

@Composable
private fun MainDashboardShell(
    viewModel: DimoViewModel,
    uiState: DimoMainUiState
) {
    val startTab = remember(uiState.isLoaded) {
        DimoTab.entries.firstOrNull { it.route == uiState.prefs.lastRoute }?.route ?: DimoTab.HOME.route
    }
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: startTab
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusMessage) {
        uiState.statusMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    fun navigateToTab(route: String) {
        viewModel.saveLastRoute(route)
        navController.navigate(route) {
            popUpTo(navController.graph.startDestinationId) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 720.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        modifier = Modifier.navigationBarsPadding(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        DimoTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelFa
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelFa,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = DimoElectricBlue,
                                    selectedTextColor = DimoElectricBlue,
                                    indicatorColor = DimoElectricBlue.copy(alpha = 0.16f)
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        DimoTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelFa
                                    )
                                },
                                label = { Text(tab.labelFa) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = startTab
                    ) {
                        composable(DimoTab.HOME.route) {
                            HomeScreen(
                                uiState = uiState,
                                onContinueLearning = { viewModel.startCurrentLesson() },
                                onStartDailyChallenge = { viewModel.startDailyChallenge() },
                                onStartVocabReview = { viewModel.startSmartReview() },
                                onOpenLearningPath = { navigateToTab(DimoTab.PATH.route) },
                                onSwitchLanguage = { viewModel.switchLanguage(it) }
                            )
                        }
                        composable(DimoTab.PATH.route) {
                            LearningPathScreen(
                                uiState = uiState,
                                onStartLesson = { viewModel.startLesson(it) }
                            )
                        }
                        composable(DimoTab.REVIEW.route) {
                            VocabNotebookScreen(
                                uiState = uiState,
                                onSpeak = { viewModel.audioManager.speak(it, false) },
                                onToggleSaved = { viewModel.toggleVocabSaved(it) },
                                onToggleDifficult = { viewModel.toggleVocabDifficult(it) },
                                onStartSmartReview = { viewModel.startSmartReview() }
                            )
                        }
                        composable(DimoTab.ACHIEVEMENTS.route) {
                            AchievementsScreen(uiState = uiState)
                        }
                        composable(DimoTab.PROFILE.route) {
                            ProfileScreen(
                                uiState = uiState,
                                onUpdateNickname = { viewModel.updateNickname(it) },
                                onUpdateAvatar = { viewModel.updateAvatar(it) },
                                onSwitchLanguage = { viewModel.switchLanguage(it) },
                                onUpdateDailyGoal = { viewModel.updateDailyGoal(it) },
                                onToggleDarkTheme = { viewModel.toggleTheme(it) },
                                onToggleSound = { viewModel.toggleSound(it) },
                                onUpdateTtsRate = { viewModel.updateTtsSpeed(it) },
                                onExportBackup = { viewModel.exportBackup(it) },
                                onImportBackup = { viewModel.importBackup(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
