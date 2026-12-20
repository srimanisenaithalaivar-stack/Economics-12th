package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.ContentRepository
import com.example.ui.DashboardUiState
import com.example.ui.components.MetricChipBox
import com.example.ui.components.ProgressRing
import com.example.ui.components.SectionBadge
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.MonoFormulaFamily
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@Composable
fun ProgressScreen(
    state: DashboardUiState,
    onUpdateName: (String) -> Unit,
    onUpdateTarget: (Int) -> Unit,
    onUpdateFontScale: (Float) -> Unit,
    onResetProgress: () -> Unit
) {
    var nameInput by remember(state.prefs.studentName) { mutableStateOf(state.prefs.studentName) }
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = SurfaceSecondary,
            title = { Text("Reset Study Progress?", color = TextMain) },
            text = { Text("This clears all completed chapters, test scores, weak topics, study streaks, and bookmarks stored locally on this phone.", color = TextSecondary) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) { Text("Reset All", color = CoralAlert, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel", color = TextMain) }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text("PROFILE & ANALYTICS", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text("Study Progress", style = MaterialTheme.typography.headlineLarge, color = TextMain)
            }
        }

        // Overall Mastery Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderHighlight, RoundedCornerShape(18.dp)),
                color = SurfaceSecondary,
                shape = RoundedCornerShape(18.dp)
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        SectionBadge("Target: ${state.prefs.targetScorePercent}% in HSC Boards")
                        Spacer(Modifier.height(8.dp))
                        Text("${state.completedChaptersCount} of 11 Modules Done", style = MaterialTheme.typography.titleLarge, color = TextMain)
                        Text(
                            "${state.recentAttempts.size} tests attempted · Avg ${state.averageTestScore}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    ProgressRing(percent = state.overallCompletionPercent, size = 78.dp, strokeWidth = 7.dp)
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricChipBox("Streak", "${state.studyStreakDays}d", AmberHighlight, Modifier.weight(1f))
                MetricChipBox("Bookmarks", "${state.bookmarks.size}", MintSecondary, Modifier.weight(1f))
                MetricChipBox("To Revise", "${state.activeWrongAnswers.size}", CoralAlert, Modifier.weight(1f))
            }
        }

        // Chapter Completion Visual Bar Chart (Canvas)
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp)),
                color = SurfaceSecondary,
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Syllabus Progress by Chapter (CH 01–11)", style = MaterialTheme.typography.titleMedium, color = TextMain)
                    Spacer(Modifier.height(4.dp))
                    Text("Green = completed · Amber = in progress", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(Modifier.height(14.dp))
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(112.dp)
                    ) {
                        val count = 11
                        val slot = size.width / count
                        val bw = slot * 0.56f
                        for (i in 1..count) {
                            val prog = state.chapterProgressMap[i]
                            val pct = when {
                                prog?.isCompleted == true -> 1f
                                prog == null -> 0.06f
                                else -> (prog.sectionsVisited.toFloat() / prog.totalSections.coerceAtLeast(1)).coerceIn(0.15f, 0.9f)
                            }
                            val barColor = when {
                                prog?.isCompleted == true -> MintSecondary
                                prog != null && prog.sectionsVisited > 0 -> AmberHighlight
                                else -> SurfaceElevated
                            }
                            val x = (i - 1) * slot + (slot - bw) / 2f
                            val barH = size.height * pct
                            drawRoundRect(
                                color = SurfaceElevated.copy(alpha = 0.45f),
                                topLeft = Offset(x, 0f),
                                size = Size(bw, size.height),
                                cornerRadius = CornerRadius(8f, 8f)
                            )
                            drawRoundRect(
                                color = barColor,
                                topLeft = Offset(x, size.height - barH),
                                size = Size(bw, barH),
                                cornerRadius = CornerRadius(8f, 8f)
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        (1..11).forEach { n ->
                            Text(
                                text = "$n",
                                fontFamily = MonoFormulaFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
        }

        // Local Study Settings
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp)),
                color = SurfaceSecondary,
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Local Study Preferences", style = MaterialTheme.typography.titleMedium, color = TextMain)

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Display Name (Stored locally)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            onClick = { onUpdateName(nameInput) },
                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.height(50.dp)
                        ) { Text("Save", fontWeight = FontWeight.Bold) }
                    }

                    Column {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Board Score Target", style = MaterialTheme.typography.bodyMedium, color = TextMain)
                            Text("${state.prefs.targetScorePercent}%", fontFamily = MonoFormulaFamily, color = MintSecondary, fontWeight = FontWeight.Bold)
                        }
                        Slider(
                            value = state.prefs.targetScorePercent.toFloat(),
                            onValueChange = { onUpdateTarget(it.toInt()) },
                            valueRange = 60f..100f,
                            colors = SliderDefaults.colors(thumbColor = MintSecondary, activeTrackColor = EmeraldPrimary)
                        )
                    }

                    Column {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Notes Reading Text Size", style = MaterialTheme.typography.bodyMedium, color = TextMain)
                            Text("${(state.prefs.readingScale * 100).toInt()}%", fontFamily = MonoFormulaFamily, color = MintSecondary, fontWeight = FontWeight.Bold)
                        }
                        Slider(
                            value = state.prefs.readingScale,
                            onValueChange = { onUpdateFontScale(it) },
                            valueRange = 0.9f..1.25f,
                            colors = SliderDefaults.colors(thumbColor = MintSecondary, activeTrackColor = EmeraldPrimary)
                        )
                    }
                }
            }
        }

        // Offline Privacy & Audit Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderHighlight, RoundedCornerShape(16.dp)),
                color = EmeraldContainer.copy(0.45f),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = MintSecondary)
                        Spacer(Modifier.width(8.dp))
                        Text("Economics Pro · Offline Verified", style = MaterialTheme.typography.titleSmall, color = TextMain)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MintSecondary, modifier = Modifier.padding(end = 6.dp))
                        Text("All ${ContentRepository.allChapters.size} HSC modules, ${ContentRepository.allDiagrams.size} graphs, ${ContentRepository.allBoardAnswers.size} answers & ${ContentRepository.allQuizQuestions.size} test questions bundled offline.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Text("No internet required · No ads · No login · No tracking · No cloud or external AI services.", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                }
            }
        }

        item {
            OutlinedButton(
                onClick = { showResetDialog = true },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("reset_progress_button")
            ) {
                Icon(Icons.Filled.DeleteForever, contentDescription = null, tint = CoralAlert)
                Spacer(Modifier.width(8.dp))
                Text("Reset All Local Progress", color = CoralAlert)
            }
            Spacer(Modifier.height(14.dp))
        }
    }
}
