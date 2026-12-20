package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.ContentRepository
import com.example.ui.DashboardUiState
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.QuickFilterPill
import com.example.ui.components.SectionBadge
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.EmeraldContainer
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
fun ChaptersScreen(
    state: DashboardUiState,
    onOpenChapter: (Int) -> Unit
) {
    val filters = listOf("All (11)", "Microeconomics", "Macroeconomics", "Completed", "In Progress")
    var selectedFilter by remember { mutableStateOf("All (11)") }

    val filteredChapters = remember(selectedFilter, state.chapterProgressMap) {
        ContentRepository.allChapters.filter { ch ->
            val prog = state.chapterProgressMap[ch.id]
            when (selectedFilter) {
                "Microeconomics" -> ch.category == "Microeconomics" || ch.category == "Foundations"
                "Macroeconomics" -> ch.category == "Macroeconomics" || ch.category == "Foundations"
                "Completed" -> prog?.isCompleted == true
                "In Progress" -> prog != null && !prog.isCompleted && prog.sectionsVisited > 0
                else -> true
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("SYLLABUS MASTER", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text("All 11 Chapters", style = MaterialTheme.typography.headlineLarge, color = TextMain)
                Spacer(Modifier.height(2.dp))
                Text(
                    "Maharashtra State Board HSC Class 12 Economics",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { label ->
                    QuickFilterPill(
                        label = label,
                        selected = selectedFilter == label,
                        onClick = { selectedFilter = label }
                    )
                }
            }
        }

        if (filteredChapters.isEmpty()) {
            item {
                EmptyStatePanel(
                    icon = Icons.Filled.MenuBook,
                    title = "No chapters match this filter",
                    description = "Try switching back to All (11) to explore the full HSC syllabus."
                )
            }
        } else {
            items(filteredChapters, key = { it.id }) { ch ->
                val prog = state.chapterProgressMap[ch.id]
                val isCompleted = prog?.isCompleted == true
                val ratio = when {
                    isCompleted -> 1f
                    prog == null -> 0f
                    else -> (prog.sectionsVisited.toFloat() / prog.totalSections.coerceAtLeast(1)).coerceIn(0f, 0.9f)
                }
                val diagCount = ContentRepository.diagramsForChapter(ch.id).size
                val qaCount = ContentRepository.boardAnswersForChapter(ch.id).size

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .border(
                            1.dp,
                            if (isCompleted) BorderHighlight else BorderSubtle,
                            RoundedCornerShape(18.dp)
                        )
                        .clickable { onOpenChapter(ch.id) }
                        .testTag("chapter_card_${ch.id}"),
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isCompleted) EmeraldContainer else SurfaceElevated)
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = ch.numberLabel,
                                        fontFamily = MonoFormulaFamily,
                                        fontWeight = FontWeight.Bold,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isCompleted) MintSecondary else TextMain
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                SectionBadge(
                                    label = ch.category,
                                    color = if (ch.category == "Macroeconomics") SkyInfo else MintSecondary,
                                    bgColor = if (ch.category == "Macroeconomics") SkyContainer else EmeraldContainer
                                )
                            }
                            if (isCompleted) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Completed", tint = MintSecondary, modifier = Modifier.size(22.dp))
                            } else if (ratio > 0f) {
                                SectionBadge("${(ratio * 100).toInt()}%", AmberHighlight, AmberContainer)
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        Text(ch.title, style = MaterialTheme.typography.titleLarge, color = TextMain)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = ch.introWhatItTeaches,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 2
                        )
                        Spacer(Modifier.height(12.dp))

                        LinearProgressIndicator(
                            progress = { ratio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(6.dp)),
                            color = if (isCompleted) MintSecondary else AmberHighlight,
                            trackColor = SurfaceElevated,
                            strokeCap = StrokeCap.Round
                        )
                        Spacer(Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Schedule, contentDescription = null, tint = TextMuted, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "${ch.estimatedMinutes} min · ${ch.definitions.size} defs · $diagCount diag · $qaCount Q&A",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextMuted
                                )
                            }
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open chapter", tint = MintSecondary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}
