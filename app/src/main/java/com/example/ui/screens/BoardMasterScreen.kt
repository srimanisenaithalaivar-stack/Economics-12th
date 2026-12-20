package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.ContentRepository
import com.example.data.model.BookmarkType
import com.example.ui.DashboardUiState
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.QuickFilterPill
import com.example.ui.components.SectionBadge
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BoardMasterScreen(
    state: DashboardUiState,
    onToggleBookmark: (String, BookmarkType, Int, String, String) -> Unit
) {
    val markFilters = listOf(0 to "All Marks", 1 to "1 Mark", 2 to "2 Marks", 3 to "3 Marks", 4 to "4 Marks", 6 to "6 Marks")
    var selectedMark by remember { mutableIntStateOf(0) }
    var selectedChapter by remember { mutableIntStateOf(0) } // 0 = All

    val answers = remember(selectedMark, selectedChapter) {
        ContentRepository.allBoardAnswers.filter { ba ->
            (selectedMark == 0 || ba.marks == selectedMark) &&
                (selectedChapter == 0 || ba.chapterId == selectedChapter)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Editorial Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(142.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, BorderHighlight, RoundedCornerShape(20.dp))
            ) {
                Image(
                    painter = painterResource(R.drawable.img_board_banner_1797747563235),
                    contentDescription = "Board Answer Master banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(BgCharcoal.copy(0.95f), BgCharcoal.copy(0.65f), BgCharcoal.copy(0.25f))
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    SectionBadge("HSC Answer-Sheet Style", MintSecondary, EmeraldContainer)
                    Spacer(Modifier.height(8.dp))
                    Text("Board Answer Master", style = MaterialTheme.typography.headlineLarge, color = TextMain)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        "${ContentRepository.allBoardAnswers.size} structured model answers · 1M to 6M",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }

        // Mark Filter Pills
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                markFilters.forEach { (m, label) ->
                    QuickFilterPill(label = label, selected = selectedMark == m, onClick = { selectedMark = m })
                }
            }
        }

        // Chapter Filter Pills
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickFilterPill(label = "All Ch", selected = selectedChapter == 0, onClick = { selectedChapter = 0 })
                ContentRepository.allChapters.forEach { ch ->
                    QuickFilterPill(label = ch.numberLabel, selected = selectedChapter == ch.id, onClick = { selectedChapter = ch.id })
                }
            }
        }

        if (answers.isEmpty()) {
            item {
                EmptyStatePanel(
                    icon = Icons.Filled.EditNote,
                    title = "No answers for this filter",
                    description = "Choose 'All Marks' or another chapter to view more model answers."
                )
            }
        } else {
            items(answers, key = { it.id }) { ba ->
                var expanded by remember(ba.id) { mutableStateOf(true) }
                val saved = state.bookmarkedIds.contains(ba.id)
                val badgeColor = when (ba.marks) {
                    1 -> SkyInfo
                    2 -> MintSecondary
                    3, 4 -> AmberHighlight
                    else -> CoralAlert
                }
                val badgeBg = when (ba.marks) {
                    1 -> SkyContainer
                    2 -> EmeraldContainer
                    3, 4 -> AmberContainer
                    else -> CoralContainer
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                SectionBadge("CH ${ba.chapterId.toString().padStart(2, '0')}", TextMain, SurfaceElevated)
                                SectionBadge("${ba.marks}M", badgeColor, badgeBg)
                                SectionBadge(ba.answerType, TextSecondary, SurfaceElevated)
                            }
                            BookmarkIconButton(
                                isBookmarked = saved,
                                contentDesc = "Bookmark answer",
                                onToggle = {
                                    onToggleBookmark(ba.id, BookmarkType.BOARD_QA, ba.chapterId, ba.question, "CH ${ba.chapterId} · ${ba.marks}-Mark Answer")
                                }
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(ba.question, style = MaterialTheme.typography.titleMedium, color = TextMain)
                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = if (expanded) "Hide Model Answer" else "Reveal Model Answer",
                            style = MaterialTheme.typography.labelLarge,
                            color = MintSecondary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { expanded = !expanded }
                                .padding(vertical = 6.dp, horizontal = 4.dp)
                        )

                        if (expanded) {
                            Spacer(Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(BgCharcoal)
                                    .border(1.dp, BorderHighlight, RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(ba.modelAnswer, style = MaterialTheme.typography.bodyMedium, color = TextMain)
                            }
                            Spacer(Modifier.height(10.dp))
                            Text("Key Scoring Terms", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                            Spacer(Modifier.height(6.dp))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                ba.scoringKeywords.forEach { kw ->
                                    SectionBadge(kw, MintSecondary, EmeraldContainer)
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("Examiner Format Tip: ${ba.examinerTip}", style = MaterialTheme.typography.bodySmall, color = AmberHighlight)
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}
