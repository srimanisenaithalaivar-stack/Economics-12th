package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.ContentRepository
import com.example.ui.DashboardUiState
import com.example.ui.components.MetricChipBox
import com.example.ui.components.ProgressRing
import com.example.ui.components.SectionBadge
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.MonoFormulaFamily
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    state: DashboardUiState,
    onOpenChapter: (Int) -> Unit,
    onOpenSearch: () -> Unit,
    onOpenNumericals: () -> Unit,
    onOpenDiagrams: () -> Unit,
    onStartWeakQuiz: () -> Unit,
    onOpenRevision: () -> Unit
) {
    val continueChapter = ContentRepository.chapterById(state.prefs.lastChapterId)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Brand Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "ECONOMICS PRO",
                        style = MaterialTheme.typography.labelSmall,
                        color = MintSecondary
                    )
                    Text(
                        text = "Welcome, ${state.prefs.studentName}",
                        style = MaterialTheme.typography.headlineLarge,
                        color = TextMain
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (state.studyStreakDays > 0) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(AmberContainer)
                                .border(1.dp, AmberHighlight.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.LocalFireDepartment, contentDescription = "Study streak", tint = AmberHighlight, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("${state.studyStreakDays}d", style = MaterialTheme.typography.labelSmall, color = AmberHighlight)
                        }
                        Spacer(Modifier.width(6.dp))
                    }
                    IconButton(
                        onClick = onOpenSearch,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SurfaceSecondary)
                            .testTag("home_search_button")
                    ) {
                        Icon(Icons.Filled.Search, contentDescription = "Search syllabus offline", tint = MintSecondary)
                    }
                }
            }
        }

        // Hero Banner with Generated Artwork & Progress Ring
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .border(1.dp, BorderHighlight, RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_economics_1797747564577),
                    contentDescription = "Economics equilibrium banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(198.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(198.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    BgCharcoal.copy(alpha = 0.94f),
                                    BgCharcoal.copy(alpha = 0.72f),
                                    BgCharcoal.copy(alpha = 0.32f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(198.dp)
                        .padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(EmeraldContainer.copy(alpha = 0.9f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(12.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("MAHARASHTRA HSC · OFFLINE", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "Master Economics.\nMaster Your Boards.",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextMain
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Target score: ${state.prefs.targetScorePercent}% · 11 Complete Modules",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                        ProgressRing(percent = state.overallCompletionPercent, size = 68.dp, strokeWidth = 6.dp)
                    }

                    Button(
                        onClick = { onOpenChapter(continueChapter.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("continue_learning_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "Continue: ${continueChapter.numberLabel} · ${continueChapter.shortTitle}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Syllabus Status Metrics Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricChipBox("Completed", "${state.completedChaptersCount}/11", MintSecondary, Modifier.weight(1f))
                MetricChipBox("In Progress", "${state.inProgressChaptersCount}", AmberHighlight, Modifier.weight(1f))
                MetricChipBox("Not Started", "${state.notStartedChaptersCount}", TextSecondary, Modifier.weight(1f))
            }
        }

        // Offline Search Quick Bar
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
                    .clickable(onClick = onOpenSearch)
                    .testTag("home_search_bar"),
                color = SurfaceSecondary
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Search, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = "Search definitions, formulas, diagrams, Q&A…",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Quick Tools Grid
        item {
            Text("Study Labs & Tools", style = MaterialTheme.typography.titleMedium, color = TextMain)
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickToolCard(
                    title = "Numerical\nMaster",
                    subtitle = "${ContentRepository.allNumericals.size} Solved Types",
                    icon = Icons.Filled.Calculate,
                    accent = MintSecondary,
                    container = EmeraldContainer,
                    onClick = onOpenNumericals,
                    modifier = Modifier.weight(1f).testTag("tool_numerical_master")
                )
                QuickToolCard(
                    title = "Diagram\nLibrary",
                    subtitle = "${ContentRepository.allDiagrams.size} Zoom Graphs",
                    icon = Icons.Filled.ShowChart,
                    accent = SkyInfo,
                    container = SkyContainer,
                    onClick = onOpenDiagrams,
                    modifier = Modifier.weight(1f).testTag("tool_diagram_library")
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickToolCard(
                    title = "Weak Topics\nDrill",
                    subtitle = "${state.activeWrongAnswers.size} To Revise",
                    icon = Icons.Filled.WarningAmber,
                    accent = if (state.activeWrongAnswers.isEmpty()) TextSecondary else CoralAlert,
                    container = if (state.activeWrongAnswers.isEmpty()) SurfaceElevated else CoralContainer,
                    onClick = onStartWeakQuiz,
                    modifier = Modifier.weight(1f).testTag("tool_weak_topics")
                )
                QuickToolCard(
                    title = "Saved\nBookmarks",
                    subtitle = "${state.bookmarks.size} Items Pinned",
                    icon = Icons.Filled.Bookmark,
                    accent = AmberHighlight,
                    container = AmberContainer,
                    onClick = onOpenRevision,
                    modifier = Modifier.weight(1f).testTag("tool_bookmarks")
                )
            }
        }

        // Weak Topics Alert Card (if any missed answers)
        if (state.activeWrongAnswers.isNotEmpty()) {
            item {
                val weakByChapter = state.activeWrongAnswers.groupBy { it.chapterId }
                    .entries.sortedByDescending { it.value.size }.take(3)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, CoralAlert.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .clickable(onClick = onStartWeakQuiz),
                    color = CoralContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = CoralAlert, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Needs Attention", style = MaterialTheme.typography.titleMedium, color = TextMain)
                            }
                            Text("Review Now →", style = MaterialTheme.typography.labelLarge, color = CoralAlert)
                        }
                        Spacer(Modifier.height(8.dp))
                        weakByChapter.forEach { (chId, items) ->
                            val ch = ContentRepository.chapterById(chId)
                            Text(
                                text = "• ${ch.numberLabel} ${ch.shortTitle}: ${items.size} missed question(s)",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMain
                            )
                        }
                    }
                }
            }
        }

        // Recent Test Scores
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent Test Scores", style = MaterialTheme.typography.titleMedium, color = TextMain)
                if (state.recentAttempts.isNotEmpty()) {
                    Text(
                        text = "Avg ${state.averageTestScore}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MintSecondary
                    )
                }
            }
        }
        if (state.recentAttempts.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("No chapter tests taken yet", style = MaterialTheme.typography.titleSmall, color = TextMain)
                            Text("Open the Practice tab to test your understanding with instant explanations.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                }
            }
        } else {
            items(state.recentAttempts.take(3)) { attempt ->
                val accent = when {
                    attempt.percentage >= 80 -> MintSecondary
                    attempt.percentage >= 50 -> AmberHighlight
                    else -> CoralAlert
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
                        .clickable {
                            if (attempt.chapterId > 0) onOpenChapter(attempt.chapterId)
                        },
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(attempt.title, style = MaterialTheme.typography.titleSmall, color = TextMain, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Score: ${attempt.score} / ${attempt.total}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(accent.copy(alpha = 0.16f))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                "${attempt.percentage}%",
                                fontFamily = MonoFormulaFamily,
                                fontWeight = FontWeight.Bold,
                                color = accent,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }

        // Bookmarked Preview
        if (state.bookmarks.isNotEmpty()) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Pinned for Revision", style = MaterialTheme.typography.titleMedium, color = TextMain)
                    Text(
                        text = "View All",
                        style = MaterialTheme.typography.labelLarge,
                        color = MintSecondary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onOpenRevision)
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }
            }
            items(state.bookmarks.take(2)) { bm ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
                        .clickable { onOpenChapter(bm.chapterId) },
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Bookmark, contentDescription = null, tint = AmberHighlight, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            SectionBadge(bm.itemType, AmberHighlight, AmberContainer)
                            Spacer(Modifier.height(4.dp))
                            Text(bm.title, style = MaterialTheme.typography.titleSmall, color = TextMain, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(bm.subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open chapter", tint = TextMuted, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        item { Spacer(Modifier.height(10.dp)) }
    }
}

@Composable
private fun QuickToolCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    container: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        color = SurfaceSecondary,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(container),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, color = TextMain)
            Spacer(Modifier.height(2.dp))
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}
