package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.ContentRepository
import com.example.data.model.BoardAnswer
import com.example.data.model.BookmarkType
import com.example.data.model.EconomicDiagram
import com.example.ui.DashboardUiState
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.DiagramZoomDialog
import com.example.ui.components.DifferenceTableCard
import com.example.ui.components.EconomicDiagramCard
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.FormulaBlockCard
import com.example.ui.components.QuickFilterPill
import com.example.ui.components.ScheduleTableCard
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
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChapterDetailScreen(
    chapterId: Int,
    state: DashboardUiState,
    onBack: () -> Unit,
    onSectionViewed: (Int, Int) -> Unit,
    onToggleComplete: (Int) -> Unit,
    onToggleBookmark: (String, BookmarkType, Int, String, String) -> Unit,
    onStartQuiz: (Int) -> Unit
) {
    val chapter = remember(chapterId) { ContentRepository.chapterById(chapterId) }
    val diagrams = remember(chapterId) { ContentRepository.diagramsForChapter(chapterId) }
    val answers = remember(chapterId) { ContentRepository.boardAnswersForChapter(chapterId) }
    val tabs = listOf("Overview", "Master Notes", "Laws & Tables", "Diagrams (${diagrams.size})", "Board Q&A")

    var selectedTab by remember { mutableIntStateOf(0) }
    var zoomedDiagram by remember { mutableStateOf<EconomicDiagram?>(null) }

    val isCompleted = state.chapterProgressMap[chapterId]?.isCompleted == true
    val isChapterBookmarked = state.bookmarkedIds.contains("ch_bm_$chapterId")
    val fontScale = state.prefs.readingScale

    LaunchedEffect(chapterId, selectedTab) {
        onSectionViewed(chapterId, selectedTab)
    }

    if (zoomedDiagram != null) {
        DiagramZoomDialog(diagram = zoomedDiagram!!, onDismiss = { zoomedDiagram = null })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceSecondary)
                .border(1.dp, BorderSubtle)
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextMain)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("${chapter.numberLabel} · ${chapter.category.uppercase()}", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextMain,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            BookmarkIconButton(
                isBookmarked = isChapterBookmarked,
                contentDesc = "Bookmark chapter",
                onToggle = {
                    onToggleBookmark("ch_bm_$chapterId", BookmarkType.CHAPTER, chapterId, "${chapter.numberLabel}: ${chapter.title}", chapter.introWhatItTeaches)
                }
            )
            IconButton(onClick = { onToggleComplete(chapterId) }, modifier = Modifier.testTag("chapter_complete_toggle")) {
                Icon(
                    imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                    contentDescription = if (isCompleted) "Mark incomplete" else "Mark chapter complete",
                    tint = if (isCompleted) MintSecondary else TextSecondary
                )
            }
        }

        // Scrollable tab pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BgCharcoal)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEachIndexed { idx, title ->
                QuickFilterPill(
                    label = title,
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx }
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderHighlight, RoundedCornerShape(18.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                SectionBadge("What This Chapter Teaches")
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    chapter.introWhatItTeaches,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = (15f * fontScale).sp, lineHeight = (23f * fontScale).sp),
                                    color = TextMain
                                )
                                Spacer(Modifier.height(14.dp))
                                SectionBadge("Why It Matters for Boards", AmberHighlight, AmberContainer)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    chapter.introWhyItMatters,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = (14f * fontScale).sp),
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Core Concepts Checklist", style = MaterialTheme.typography.titleMedium, color = TextMain)
                                Spacer(Modifier.height(8.dp))
                                chapter.coreConceptsList.forEachIndexed { i, item ->
                                    Text("${i + 1}. $item", style = MaterialTheme.typography.bodyMedium, color = TextSecondary, modifier = Modifier.padding(vertical = 3.dp))
                                }
                            }
                        }
                    }
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                SectionBadge("Quick Chapter Summary", MintSecondary, EmeraldContainer)
                                Spacer(Modifier.height(8.dp))
                                chapter.summaryPoints.forEach { pt ->
                                    Text("• $pt", style = MaterialTheme.typography.bodyMedium, color = TextMain, modifier = Modifier.padding(vertical = 3.dp))
                                }
                            }
                        }
                    }
                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, AmberHighlight.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
                            color = AmberContainer.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = AmberHighlight, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Board Exam Writing Tips", style = MaterialTheme.typography.titleSmall, color = AmberHighlight)
                                }
                                Spacer(Modifier.height(8.dp))
                                chapter.lastMinuteTips.forEach { tip ->
                                    Text("→ $tip", style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.padding(vertical = 3.dp))
                                }
                            }
                        }
                    }
                    item {
                        Column {
                            Text("Key Terms", style = MaterialTheme.typography.titleSmall, color = TextSecondary)
                            Spacer(Modifier.height(8.dp))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                chapter.keyTerms.forEach { term ->
                                    SectionBadge(term, SkyInfo, SkyContainer)
                                }
                            }
                        }
                    }
                }

                1 -> {
                    items(chapter.conceptSections, key = { it.id }) { sec ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(sec.title, style = MaterialTheme.typography.titleLarge, color = MintSecondary)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    sec.explanation,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = (15f * fontScale).sp, lineHeight = (23f * fontScale).sp),
                                    color = TextMain
                                )
                                Spacer(Modifier.height(10.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(EmeraldContainer.copy(alpha = 0.7f))
                                        .padding(12.dp)
                                ) {
                                    Column {
                                        Text("IN SIMPLE WORDS", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                                        Spacer(Modifier.height(3.dp))
                                        Text(sec.simpleTerms, style = MaterialTheme.typography.bodyMedium, color = TextMain)
                                    }
                                }
                                Spacer(Modifier.height(8.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SurfaceElevated)
                                        .padding(12.dp)
                                ) {
                                    Column {
                                        Text("PRACTICAL EXAMPLE", style = MaterialTheme.typography.labelSmall, color = AmberHighlight)
                                        Spacer(Modifier.height(3.dp))
                                        Text(sec.practicalExample, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    }
                                }
                                if (sec.keyPoints.isNotEmpty()) {
                                    Spacer(Modifier.height(10.dp))
                                    sec.keyPoints.forEach { kp ->
                                        Text("✓ $kp", style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.padding(vertical = 2.dp))
                                    }
                                }
                            }
                        }
                    }

                    // Definitions
                    if (chapter.definitions.isNotEmpty()) {
                        item {
                            Text("Important Textbook Definitions", style = MaterialTheme.typography.titleMedium, color = TextMain)
                        }
                        items(chapter.definitions, key = { it.id }) { def ->
                            val saved = state.bookmarkedIds.contains(def.id)
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                                color = SurfaceSecondary,
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text(def.term, style = MaterialTheme.typography.titleMedium, color = MintSecondary, modifier = Modifier.weight(1f))
                                        BookmarkIconButton(
                                            isBookmarked = saved,
                                            contentDesc = "Bookmark definition",
                                            onToggle = { onToggleBookmark(def.id, BookmarkType.DEFINITION, chapterId, def.term, def.simpleMeaning) }
                                        )
                                    }
                                    Text("\"${def.definition}\"", style = MaterialTheme.typography.bodyMedium, color = TextMain)
                                    Spacer(Modifier.height(6.dp))
                                    Text("Simple meaning: ${def.simpleMeaning}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    Spacer(Modifier.height(8.dp))
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        def.keywords.forEach { kw -> SectionBadge(kw, AmberHighlight, AmberContainer) }
                                    }
                                }
                            }
                        }
                    }

                    // Features
                    if (chapter.features.isNotEmpty()) {
                        item {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                                color = SurfaceSecondary,
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text("Characteristics & Features", style = MaterialTheme.typography.titleMedium, color = TextMain)
                                    Spacer(Modifier.height(10.dp))
                                    chapter.features.forEachIndexed { idx, p ->
                                        Text("${idx + 1}. ${p.title}", style = MaterialTheme.typography.titleSmall, color = MintSecondary)
                                        Text(p.detail, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                        if (p.example.isNotEmpty()) {
                                            Text("Ex: ${p.example}", style = MaterialTheme.typography.labelSmall, color = AmberHighlight)
                                        }
                                        Spacer(Modifier.height(8.dp))
                                    }
                                }
                            }
                        }
                    }

                    // Pros / Cons
                    if (chapter.advantages.isNotEmpty()) {
                        item {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, BorderHighlight, RoundedCornerShape(16.dp)),
                                color = EmeraldContainer.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.ThumbUp, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(chapter.prosTitle, style = MaterialTheme.typography.titleMedium, color = TextMain)
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    chapter.advantages.forEach { p ->
                                        Text("• ${p.title}: ${p.detail}", style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.padding(vertical = 3.dp))
                                    }
                                }
                            }
                        }
                    }
                    if (chapter.disadvantages.isNotEmpty()) {
                        item {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, CoralAlert.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
                                color = CoralContainer.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Filled.ThumbDown, contentDescription = null, tint = CoralAlert, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(chapter.consTitle, style = MaterialTheme.typography.titleMedium, color = TextMain)
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    chapter.disadvantages.forEach { p ->
                                        Text("• ${p.title}: ${p.detail}", style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.padding(vertical = 3.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                2 -> {
                    // Laws
                    items(chapter.laws, key = { it.id }) { law ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderHighlight, RoundedCornerShape(18.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Gavel, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(law.title, style = MaterialTheme.typography.titleLarge, color = TextMain)
                                }
                                Spacer(Modifier.height(8.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(BgCharcoal)
                                        .padding(12.dp)
                                ) {
                                    Text(law.statement, style = MaterialTheme.typography.bodyMedium, color = MintSecondary, fontWeight = FontWeight.Medium)
                                }
                                Spacer(Modifier.height(10.dp))
                                Text("Explanation", style = MaterialTheme.typography.titleSmall, color = TextMain)
                                Text(law.explanation, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                Spacer(Modifier.height(10.dp))
                                Text("Key Assumptions", style = MaterialTheme.typography.titleSmall, color = SkyInfo)
                                law.assumptions.forEachIndexed { idx, a -> Text("${idx + 1}. $a", style = MaterialTheme.typography.bodySmall, color = TextMain) }
                                Spacer(Modifier.height(10.dp))
                                Text("Exceptions & Limitations", style = MaterialTheme.typography.titleSmall, color = AmberHighlight)
                                law.exceptions.forEachIndexed { idx, e -> Text("${idx + 1}. $e", style = MaterialTheme.typography.bodySmall, color = TextMain) }
                            }
                        }
                    }

                    // Differences
                    items(chapter.differences, key = { it.id }) { diff ->
                        DifferenceTableCard(
                            diff = diff,
                            isBookmarked = state.bookmarkedIds.contains(diff.id),
                            onToggleBookmark = { onToggleBookmark(diff.id, BookmarkType.DIFFERENCE, chapterId, diff.title, "${diff.leftHeader} vs ${diff.rightHeader}") }
                        )
                    }

                    // Schedules
                    items(chapter.schedules, key = { it.id }) { sch -> ScheduleTableCard(sch) }

                    // Formulas
                    items(chapter.formulas, key = { it.id }) { f ->
                        FormulaBlockCard(
                            formula = f,
                            isBookmarked = state.bookmarkedIds.contains(f.id),
                            onToggleBookmark = { onToggleBookmark(f.id, BookmarkType.FORMULA, chapterId, f.title, f.expression.replace("\n", " | ")) }
                        )
                    }

                    if (chapter.laws.isEmpty() && chapter.differences.isEmpty() && chapter.schedules.isEmpty() && chapter.formulas.isEmpty()) {
                        item {
                            EmptyStatePanel(Icons.Filled.Gavel, "No separate formulas in this chapter", "Check Master Notes and Diagrams tabs for full theory coverage.")
                        }
                    }
                }

                3 -> {
                    if (diagrams.isEmpty()) {
                        item {
                            EmptyStatePanel(
                                icon = Icons.Filled.Lightbulb,
                                title = "Theory-Focused Chapter",
                                description = "This chapter focuses on concepts, definitions, and structured distinctions. Visit the Diagram Library to view all 16 syllabus graphs."
                            )
                        }
                    } else {
                        items(diagrams, key = { it.id }) { diag ->
                            EconomicDiagramCard(diagram = diag, onEnlarge = { zoomedDiagram = diag })
                        }
                    }
                }

                4 -> {
                    items(answers, key = { it.id }) { ba ->
                        BoardAnswerInlineCard(
                            answer = ba,
                            isBookmarked = state.bookmarkedIds.contains(ba.id),
                            onToggleBookmark = {
                                onToggleBookmark(ba.id, BookmarkType.BOARD_QA, chapterId, ba.question, "${ba.marks}-Mark Model Answer")
                            }
                        )
                    }
                }
            }

            // Bottom action buttons on every tab
            item {
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onToggleComplete(chapterId) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("chapter_mark_done_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = MintSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isCompleted) "Completed" else "Mark Done", color = TextMain)
                    }
                    Button(
                        onClick = { onStartQuiz(chapterId) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("chapter_take_test_button")
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Take Test", fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BoardAnswerInlineCard(
    answer: BoardAnswer,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val badgeColor = when (answer.marks) {
        1 -> SkyInfo
        2 -> MintSecondary
        3 -> AmberHighlight
        4 -> AmberHighlight
        else -> CoralAlert
    }
    val badgeBg = when (answer.marks) {
        1 -> SkyContainer
        2 -> EmeraldContainer
        3, 4 -> AmberContainer
        else -> CoralContainer
    }
    Surface(
        modifier = modifier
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    SectionBadge("${answer.marks} ${if (answer.marks == 1) "Mark" else "Marks"}", badgeColor, badgeBg)
                    SectionBadge(answer.answerType, TextSecondary, SurfaceElevated)
                }
                BookmarkIconButton(isBookmarked, "Bookmark board answer", onToggleBookmark)
            }
            Spacer(Modifier.height(8.dp))
            Text(answer.question, style = MaterialTheme.typography.titleMedium, color = TextMain)
            Spacer(Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(BgCharcoal)
                    .border(1.dp, BorderHighlight, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Text(answer.modelAnswer, style = MaterialTheme.typography.bodyMedium, color = TextMain)
            }
            Spacer(Modifier.height(10.dp))
            Text("Scoring Keywords:", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
            Spacer(Modifier.height(5.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                answer.scoringKeywords.forEach { kw -> SectionBadge(kw, MintSecondary, EmeraldContainer) }
            }
            Spacer(Modifier.height(8.dp))
            Text("Presentation Tip: ${answer.examinerTip}", style = MaterialTheme.typography.bodySmall, color = AmberHighlight)
        }
    }
}
