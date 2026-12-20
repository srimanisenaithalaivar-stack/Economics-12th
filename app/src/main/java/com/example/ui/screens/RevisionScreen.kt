package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.data.content.ContentRepository
import com.example.data.model.BookmarkType
import com.example.ui.DashboardUiState
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.DifferenceTableCard
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.FormulaBlockCard
import com.example.ui.components.QuickFilterPill
import com.example.ui.components.SectionBadge
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RevisionScreen(
    state: DashboardUiState,
    initialTab: Int = 0,
    onOpenChapter: (Int) -> Unit,
    onOpenDiagrams: () -> Unit,
    onToggleBookmark: (String, BookmarkType, Int, String, String) -> Unit,
    onRemoveBookmark: (String) -> Unit
) {
    val tabs = listOf("Summaries", "Definitions", "Differences", "Formulas", "Keywords", "Bookmarks (${state.bookmarks.size})")
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Text("SMART REVISION CENTRE", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
            Text("Last-Minute Revision", style = MaterialTheme.typography.headlineLarge, color = TextMain)
            Text("Summaries · Definitions · Differences · Formulas · Bookmarks", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEachIndexed { idx, label ->
                QuickFilterPill(label = label, selected = selectedTab == idx, onClick = { selectedTab = idx })
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, BorderHighlight, RoundedCornerShape(16.dp))
                                .clickable(onClick = onOpenDiagrams),
                            color = SkyContainer.copy(0.45f)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Quick Diagram Sheet", style = MaterialTheme.typography.titleSmall, color = TextMain)
                                    Text("Review all 16 accurately plotted graphs before your exam", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                }
                                Icon(Icons.Filled.ShowChart, contentDescription = null, tint = SkyInfo, modifier = Modifier.size(24.dp))
                            }
                        }
                    }
                    items(ContentRepository.allChapters, key = { it.id }) { ch ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
                                .clickable { onOpenChapter(ch.id) },
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    SectionBadge(ch.numberLabel)
                                    Text("Open Notes →", style = MaterialTheme.typography.labelLarge, color = MintSecondary)
                                }
                                Spacer(Modifier.height(6.dp))
                                Text(ch.title, style = MaterialTheme.typography.titleMedium, color = TextMain)
                                Spacer(Modifier.height(6.dp))
                                ch.summaryPoints.forEach { pt ->
                                    Text("• $pt", style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.padding(vertical = 2.dp))
                                }
                            }
                        }
                    }
                }

                1 -> {
                    items(ContentRepository.allDefinitions, key = { it.id }) { def ->
                        val saved = state.bookmarkedIds.contains(def.id)
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        SectionBadge("CH ${def.chapterId.toString().padStart(2, '0')}")
                                        Spacer(Modifier.height(4.dp))
                                        Text(def.term, style = MaterialTheme.typography.titleMedium, color = MintSecondary)
                                    }
                                    BookmarkIconButton(
                                        isBookmarked = saved,
                                        contentDesc = "Bookmark definition",
                                        onToggle = { onToggleBookmark(def.id, BookmarkType.DEFINITION, def.chapterId, def.term, def.simpleMeaning) }
                                    )
                                }
                                Text(def.definition, style = MaterialTheme.typography.bodySmall, color = TextMain)
                                Spacer(Modifier.height(4.dp))
                                Text("Simple: ${def.simpleMeaning}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                }

                2 -> {
                    items(ContentRepository.allDifferences, key = { it.id }) { diff ->
                        DifferenceTableCard(
                            diff = diff,
                            isBookmarked = state.bookmarkedIds.contains(diff.id),
                            onToggleBookmark = { onToggleBookmark(diff.id, BookmarkType.DIFFERENCE, diff.chapterId, diff.title, "${diff.leftHeader} vs ${diff.rightHeader}") }
                        )
                    }
                }

                3 -> {
                    items(ContentRepository.allFormulas, key = { it.id }) { f ->
                        FormulaBlockCard(
                            formula = f,
                            isBookmarked = state.bookmarkedIds.contains(f.id),
                            onToggleBookmark = { onToggleBookmark(f.id, BookmarkType.FORMULA, f.chapterId, f.title, f.expression.replace("\n", " | ")) }
                        )
                    }
                }

                4 -> {
                    items(ContentRepository.allChapters, key = { "kw_${it.id}" }) { ch ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                SectionBadge("${ch.numberLabel} · ${ch.shortTitle}")
                                Spacer(Modifier.height(8.dp))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    ch.keyTerms.forEach { term -> SectionBadge(term, AmberHighlight, AmberContainer) }
                                }
                                Spacer(Modifier.height(8.dp))
                                ch.lastMinuteTips.forEach { tip ->
                                    Text("→ $tip", style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.padding(vertical = 2.dp))
                                }
                            }
                        }
                    }
                }

                5 -> {
                    if (state.bookmarks.isEmpty()) {
                        item {
                            EmptyStatePanel(
                                icon = Icons.Filled.Bookmark,
                                title = "No Bookmarks Yet",
                                description = "Tap the bookmark icon on any definition, formula, comparison, numerical, or board answer to create your personal revision sheet."
                            )
                        }
                    } else {
                        items(state.bookmarks, key = { it.itemId }) { bm ->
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
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            SectionBadge(bm.itemType, AmberHighlight, AmberContainer)
                                            SectionBadge("CH ${bm.chapterId.toString().padStart(2, '0')}", MintSecondary, EmeraldContainer)
                                        }
                                        Spacer(Modifier.height(6.dp))
                                        Text(bm.title, style = MaterialTheme.typography.titleSmall, color = TextMain)
                                        Text(bm.subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 2)
                                    }
                                    IconButton(onClick = { onRemoveBookmark(bm.itemId) }) {
                                        Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove bookmark", tint = CoralAlert)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}
