package com.example

import android.os.Bundle
import com.example.ui.EconomicsViewModel
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.BoardMasterScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ChaptersScreen
import com.example.ui.screens.DiagramLibraryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.NumericalMasterScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizSessionScreen
import com.example.ui.screens.RevisionScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.EconomicsProTheme
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMuted

private object Routes {
    const val HOME = "home"
    const val CHAPTERS = "chapters"
    const val BOARD = "board"
    const val PRACTICE = "practice"
    const val REVISION = "revision"
    const val REVISION_BOOKMARKS = "revision_bookmarks"
    const val PROGRESS = "progress"
    const val SEARCH = "search"
    const val NUMERICALS = "numericals"
    const val DIAGRAMS = "diagrams"
    const val CHAPTER_DETAIL = "chapter/{chapterId}"
    const val QUIZ = "quiz/{chapterId}"

    fun chapterDetail(id: Int) = "chapter/$id"
    fun quiz(chapterId: Int) = "quiz/$chapterId"
}

private data class NavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

private val bottomTabs = listOf(
    NavTab(Routes.HOME, "Home", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    NavTab(Routes.CHAPTERS, "Chapters", Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "nav_chapters"),
    NavTab(Routes.BOARD, "Board", Icons.Filled.EditNote, Icons.Outlined.EditNote, "nav_board"),
    NavTab(Routes.PRACTICE, "Practice", Icons.Filled.Quiz, Icons.Outlined.Quiz, "nav_practice"),
    NavTab(Routes.REVISION, "Revision", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, "nav_revision"),
    NavTab(Routes.PROGRESS, "Progress", Icons.Filled.Insights, Icons.Outlined.Insights, "nav_progress")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EconomicsProTheme {
                EconomicsProApp()
            }
        }
    }
}

@Composable
private fun EconomicsProApp(vm: EconomicsViewModel = viewModel()) {
    val navController = rememberNavController()
    val state by vm.uiState.collectAsStateWithLifecycle()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    val showBottomBar = currentRoute in setOf(
        Routes.HOME, Routes.CHAPTERS, Routes.BOARD, Routes.PRACTICE, Routes.REVISION, Routes.REVISION_BOOKMARKS, Routes.PROGRESS
    )

    Scaffold(
        containerColor = BgCharcoal,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                EconomicsBottomBar(
                    currentRoute = if (currentRoute == Routes.REVISION_BOOKMARKS) Routes.REVISION else currentRoute,
                    onSelect = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BgCharcoal)
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(innerPadding)
                .let { mod ->
                    if (!showBottomBar) mod.windowInsetsPadding(WindowInsets.navigationBars) else mod
                }
        ) {
            NavHost(navController = navController, startDestination = Routes.HOME) {
                composable(Routes.HOME) {
                    HomeScreen(
                        state = state,
                        onOpenChapter = { id -> navController.navigate(Routes.chapterDetail(id)) },
                        onOpenSearch = { navController.navigate(Routes.SEARCH) },
                        onOpenNumericals = { navController.navigate(Routes.NUMERICALS) },
                        onOpenDiagrams = { navController.navigate(Routes.DIAGRAMS) },
                        onStartWeakQuiz = { navController.navigate(Routes.quiz(0)) },
                        onOpenRevision = { navController.navigate(Routes.REVISION_BOOKMARKS) }
                    )
                }
                composable(Routes.CHAPTERS) {
                    ChaptersScreen(
                        state = state,
                        onOpenChapter = { id -> navController.navigate(Routes.chapterDetail(id)) }
                    )
                }
                composable(Routes.BOARD) {
                    BoardMasterScreen(
                        state = state,
                        onToggleBookmark = vm::toggleBookmark
                    )
                }
                composable(Routes.PRACTICE) {
                    PracticeScreen(
                        state = state,
                        onStartChapterQuiz = { id -> navController.navigate(Routes.quiz(id)) },
                        onStartWeakQuiz = { navController.navigate(Routes.quiz(0)) },
                        onOpenNumericals = { navController.navigate(Routes.NUMERICALS) },
                        onOpenDiagrams = { navController.navigate(Routes.DIAGRAMS) }
                    )
                }
                composable(Routes.REVISION) {
                    RevisionScreen(
                        state = state,
                        initialTab = 0,
                        onOpenChapter = { id -> navController.navigate(Routes.chapterDetail(id)) },
                        onOpenDiagrams = { navController.navigate(Routes.DIAGRAMS) },
                        onToggleBookmark = vm::toggleBookmark,
                        onRemoveBookmark = vm::removeBookmark
                    )
                }
                composable(Routes.REVISION_BOOKMARKS) {
                    RevisionScreen(
                        state = state,
                        initialTab = 5,
                        onOpenChapter = { id -> navController.navigate(Routes.chapterDetail(id)) },
                        onOpenDiagrams = { navController.navigate(Routes.DIAGRAMS) },
                        onToggleBookmark = vm::toggleBookmark,
                        onRemoveBookmark = vm::removeBookmark
                    )
                }
                composable(Routes.PROGRESS) {
                    ProgressScreen(
                        state = state,
                        onUpdateName = vm::updateStudentName,
                        onUpdateTarget = vm::updateTargetScore,
                        onUpdateFontScale = vm::updateReadingScale,
                        onResetProgress = vm::resetAllProgress
                    )
                }
                composable(Routes.SEARCH) {
                    SearchScreen(
                        onBack = { navController.popBackStack() },
                        onOpenChapter = { id -> navController.navigate(Routes.chapterDetail(id)) }
                    )
                }
                composable(Routes.NUMERICALS) {
                    NumericalMasterScreen(
                        state = state,
                        onBack = { navController.popBackStack() },
                        onToggleBookmark = vm::toggleBookmark
                    )
                }
                composable(Routes.DIAGRAMS) {
                    DiagramLibraryScreen(onBack = { navController.popBackStack() })
                }
                composable(
                    route = Routes.CHAPTER_DETAIL,
                    arguments = listOf(navArgument("chapterId") { type = NavType.IntType })
                ) { entry ->
                    val chapterId = entry.arguments?.getInt("chapterId") ?: 1
                    ChapterDetailScreen(
                        chapterId = chapterId,
                        state = state,
                        onBack = { navController.popBackStack() },
                        onSectionViewed = vm::markChapterOpened,
                        onToggleComplete = vm::toggleChapterCompleted,
                        onToggleBookmark = vm::toggleBookmark,
                        onStartQuiz = { id -> navController.navigate(Routes.quiz(id)) }
                    )
                }
                composable(
                    route = Routes.QUIZ,
                    arguments = listOf(navArgument("chapterId") { type = NavType.IntType })
                ) { entry ->
                    val chapterId = entry.arguments?.getInt("chapterId") ?: 1
                    QuizSessionScreen(
                        chapterId = chapterId,
                        weakQuestionIds = state.activeWrongAnswers.map { it.questionId },
                        onBack = { navController.popBackStack() },
                        onQuizFinished = vm::recordQuizAttempt
                    )
                }
            }
        }
    }
}

@Composable
private fun EconomicsBottomBar(
    currentRoute: String?,
    onSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceSecondary)
            .border(1.dp, BorderSubtle)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomTabs.forEach { tab ->
                val selected = currentRoute == tab.route
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSelect(tab.route) }
                        .testTag(tab.tag),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (selected) EmeraldContainer else androidx.compose.ui.graphics.Color.Transparent)
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                            contentDescription = tab.label,
                            tint = if (selected) MintSecondary else TextMuted,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = tab.label,
                        fontSize = 10.sp,
                        lineHeight = 12.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) MintSecondary else TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
