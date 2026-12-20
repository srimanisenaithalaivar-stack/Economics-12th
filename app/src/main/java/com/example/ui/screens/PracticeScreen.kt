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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.ContentRepository
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.ui.DashboardUiState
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
import com.example.ui.theme.SkyContainer
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextSecondary

@Composable
fun PracticeScreen(
    state: DashboardUiState,
    onStartChapterQuiz: (Int) -> Unit,
    onStartWeakQuiz: () -> Unit,
    onOpenNumericals: () -> Unit,
    onOpenDiagrams: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("TEST & APPLY", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text("Practice Arena", style = MaterialTheme.typography.headlineLarge, color = TextMain)
                Text(
                    "${ContentRepository.allQuizQuestions.size} chapter questions · MCQ, T/F, Fill-in, Match, Application & Short Answer",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        // Numerical Master Promo Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .border(1.dp, BorderHighlight, RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpenNumericals)
                    .testTag("practice_numerical_banner")
            ) {
                Image(
                    painter = painterResource(R.drawable.img_numerical_banner_1797747564118),
                    contentDescription = "Numerical Master Lab",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.horizontalGradient(listOf(BgCharcoal.copy(0.95f), BgCharcoal.copy(0.55f))))
                )
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        SectionBadge("Formulas + Calculator", MintSecondary, EmeraldContainer)
                        Spacer(Modifier.height(6.dp))
                        Text("Numerical Master Lab", style = MaterialTheme.typography.titleLarge, color = TextMain)
                        Text("Utility, Elasticity, Index & National Income", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Icon(Icons.Filled.Calculate, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(32.dp))
                }
            }
        }

        // Weak Topics & Diagram Library Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, if (state.activeWrongAnswers.isEmpty()) BorderSubtle else CoralAlert.copy(0.45f), RoundedCornerShape(16.dp))
                        .clickable(onClick = onStartWeakQuiz),
                    color = if (state.activeWrongAnswers.isEmpty()) SurfaceSecondary else CoralContainer.copy(0.6f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = if (state.activeWrongAnswers.isEmpty()) TextSecondary else CoralAlert, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("Weak Drill", style = MaterialTheme.typography.titleSmall, color = TextMain)
                        Text("${state.activeWrongAnswers.size} missed Qs", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
                        .clickable(onClick = onOpenDiagrams),
                    color = SkyContainer.copy(0.55f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Icon(Icons.Filled.ShowChart, contentDescription = null, tint = SkyInfo, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("Diagram Lab", style = MaterialTheme.typography.titleSmall, color = TextMain)
                        Text("${ContentRepository.allDiagrams.size} syllabus plots", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(4.dp))
            Text("Chapter-Wise Tests (11 Modules)", style = MaterialTheme.typography.titleMedium, color = TextMain)
        }

        items(ContentRepository.allChapters, key = { it.id }) { ch ->
            val qCount = ContentRepository.quizForChapter(ch.id).size
            val bestScore = state.recentAttempts.filter { it.chapterId == ch.id }.maxOfOrNull { it.percentage }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
                    .clickable { onStartChapterQuiz(ch.id) }
                    .testTag("start_quiz_ch_${ch.id}"),
                color = SurfaceSecondary,
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            SectionBadge(ch.numberLabel)
                            if (bestScore != null) {
                                SectionBadge("Best $bestScore%", AmberHighlight, AmberContainer)
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(ch.title, style = MaterialTheme.typography.titleSmall, color = TextMain)
                        Text("$qCount questions · Randomized order", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(EmeraldContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = "Start test", tint = MintSecondary)
                    }
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
fun QuizSessionScreen(
    chapterId: Int, // 0 = Weak Topics / Mixed Review
    weakQuestionIds: List<String>,
    onBack: () -> Unit,
    onQuizFinished: (chapterId: Int, title: String, score: Int, total: Int, missedIds: List<String>, correctIds: List<String>) -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val sessionTitle = remember(chapterId) {
        if (chapterId == 0) "Weak Topics Revision Test"
        else "${ContentRepository.chapterById(chapterId).numberLabel}: ${ContentRepository.chapterById(chapterId).shortTitle}"
    }
    val questions: List<QuizQuestion> = remember(chapterId, seed) {
        val base = if (chapterId == 0) {
            val mapped = weakQuestionIds.mapNotNull { ContentRepository.questionById(it) }
            if (mapped.isNotEmpty()) mapped else ContentRepository.allQuizQuestions.shuffled().take(10)
        } else {
            ContentRepository.quizForChapter(chapterId)
        }
        base.shuffled()
    }

    var currentIndex by remember(seed) { mutableIntStateOf(0) }
    var selectedOption by remember(seed, currentIndex) { mutableStateOf<String?>(null) }
    var isAnswered by remember(seed, currentIndex) { mutableStateOf(false) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var finished by remember(seed) { mutableStateOf(false) }
    val missedIds = remember(seed) { mutableStateListOf<String>() }
    val correctIds = remember(seed) { mutableStateListOf<String>() }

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
            IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit quiz", tint = TextMain)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("CHAPTER TEST", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text(sessionTitle, style = MaterialTheme.typography.titleMedium, color = TextMain)
            }
            if (!finished) {
                SectionBadge("${currentIndex + 1} / ${questions.size}", TextMain, SurfaceElevated)
            }
        }

        if (finished) {
            val pct = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ProgressRing(percent = pct, size = 112.dp, strokeWidth = 10.dp)
                Spacer(Modifier.height(20.dp))
                Text(
                    text = when {
                        pct >= 80 -> "Board-Ready Mastery!"
                        pct >= 50 -> "Solid Progress!"
                        else -> "Keep Revising!"
                    },
                    style = MaterialTheme.typography.headlineLarge,
                    color = TextMain
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "You scored $score out of ${questions.size}. Missed questions were saved to Weak Topics automatically.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(Modifier.height(28.dp))
                Button(
                    onClick = { seed++ },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("quiz_retake_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Retake (New Order)", fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onBack,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("Done", color = TextMain)
                }
            }
            return
        }

        val q = questions[currentIndex]
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1) },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp),
            color = MintSecondary,
            trackColor = SurfaceElevated,
            strokeCap = StrokeCap.Round
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SectionBadge(q.type.label, SkyInfo, SkyContainer)
                Spacer(Modifier.height(10.dp))
                Text(q.prompt, style = MaterialTheme.typography.headlineSmall, color = TextMain)
            }

            if (q.matchPairs.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp)),
                        color = SurfaceElevated,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("PAIR REFERENCE", style = MaterialTheme.typography.labelSmall, color = AmberHighlight)
                            q.matchPairs.forEach { (l, r) ->
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(l, style = MaterialTheme.typography.bodySmall, color = TextMain)
                                    Text(r, style = MaterialTheme.typography.bodySmall, color = MintSecondary)
                                }
                            }
                        }
                    }
                }
            }

            if (q.type == QuestionType.SHORT_ANSWER) {
                item {
                    if (!isAnswered) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, BorderHighlight, RoundedCornerShape(14.dp)),
                            color = SurfaceSecondary,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Recall the key points in your mind, then tap below to check against the model answer.", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                Spacer(Modifier.height(12.dp))
                                Button(
                                    onClick = { isAnswered = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp)
                                ) {
                                    Text("Reveal Model Answer", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    } else {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MintSecondary.copy(0.45f), RoundedCornerShape(14.dp)),
                            color = EmeraldContainer.copy(0.6f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("MODEL ANSWER", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                                Spacer(Modifier.height(6.dp))
                                Text(q.correctAnswer, style = MaterialTheme.typography.bodyMedium, color = TextMain)
                                Spacer(Modifier.height(8.dp))
                                Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = AmberHighlight)
                                if (selectedOption == null) {
                                    Spacer(Modifier.height(12.dp))
                                    Text("Self-Assess:", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                    Spacer(Modifier.height(8.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                        OutlinedButton(
                                            onClick = {
                                                selectedOption = "missed"
                                                missedIds.add(q.id)
                                            },
                                            modifier = Modifier.weight(1f).height(48.dp)
                                        ) { Text("Need Revision", color = CoralAlert) }
                                        Button(
                                            onClick = {
                                                selectedOption = "got_it"
                                                score++
                                                correctIds.add(q.id)
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                                            modifier = Modifier.weight(1f).height(48.dp)
                                        ) { Text("Got It!", fontWeight = FontWeight.Bold) }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                items(q.options) { opt ->
                    val isSelected = selectedOption == opt
                    val isRight = opt == q.correctAnswer
                    val bg = when {
                        !isAnswered -> SurfaceSecondary
                        isRight -> EmeraldContainer
                        isSelected && !isRight -> CoralContainer
                        else -> SurfaceSecondary
                    }
                    val border = when {
                        !isAnswered -> BorderSubtle
                        isRight -> MintSecondary
                        isSelected && !isRight -> CoralAlert
                        else -> BorderSubtle
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .border(1.2.dp, border, RoundedCornerShape(14.dp))
                            .clickable(enabled = !isAnswered) {
                                selectedOption = opt
                                isAnswered = true
                                if (opt == q.correctAnswer) {
                                    score++
                                    correctIds.add(q.id)
                                } else {
                                    missedIds.add(q.id)
                                }
                            },
                        color = bg
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyLarge, color = TextMain, modifier = Modifier.weight(1f))
                            if (isAnswered && isRight) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = MintSecondary)
                            } else if (isAnswered && isSelected && !isRight) {
                                Icon(Icons.Filled.Cancel, contentDescription = "Incorrect", tint = CoralAlert)
                            }
                        }
                    }
                }

                if (isAnswered) {
                    item {
                        val wasCorrect = selectedOption == q.correctAnswer
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, if (wasCorrect) MintSecondary.copy(0.4f) else AmberHighlight.copy(0.4f), RoundedCornerShape(14.dp)),
                            color = SurfaceElevated,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = if (wasCorrect) "Correct! Explanation:" else "Answer: ${q.correctAnswer}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (wasCorrect) MintSecondary else AmberHighlight
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = TextMain)
                            }
                        }
                    }
                }
            }
        }

        // Bottom Next Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceSecondary)
                .border(1.dp, BorderSubtle)
                .padding(16.dp)
        ) {
            val canAdvance = if (q.type == QuestionType.SHORT_ANSWER) selectedOption != null else isAnswered
            Button(
                onClick = {
                    if (currentIndex + 1 < questions.size) {
                        currentIndex++
                    } else {
                        finished = true
                        onQuizFinished(chapterId, sessionTitle, score, questions.size, missedIds.toList(), correctIds.toList())
                    }
                },
                enabled = canAdvance,
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = BgCharcoal),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("quiz_next_button")
            ) {
                Text(
                    if (currentIndex + 1 < questions.size) "Next Question" else "Finish & Save Score",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
