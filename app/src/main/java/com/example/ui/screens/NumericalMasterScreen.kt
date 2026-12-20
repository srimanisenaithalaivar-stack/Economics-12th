package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.ContentRepository
import com.example.data.model.BookmarkType
import com.example.ui.DashboardUiState
import com.example.ui.components.BookmarkIconButton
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
import com.example.ui.theme.TextSecondary
import kotlin.math.abs

@Composable
fun NumericalMasterScreen(
    state: DashboardUiState,
    onBack: () -> Unit,
    onToggleBookmark: (String, BookmarkType, Int, String, String) -> Unit
) {
    val categories = listOf("All", "Utility", "Elasticity", "Supply", "Index Numbers", "National Income")
    var selectedCategory by remember { mutableStateOf("All") }

    val itemsList = remember(selectedCategory) {
        if (selectedCategory == "All") ContentRepository.allNumericals
        else ContentRepository.allNumericals.filter { it.category == selectedCategory }
    }

    // Live interactive offline calculator state (Elasticity of Demand)
    var p0Text by remember { mutableStateOf("20") }
    var p1Text by remember { mutableStateOf("25") }
    var q0Text by remember { mutableStateOf("100") }
    var q1Text by remember { mutableStateOf("80") }

    val edResult = remember(p0Text, p1Text, q0Text, q1Text) {
        val p0 = p0Text.toDoubleOrNull()
        val p1 = p1Text.toDoubleOrNull()
        val q0 = q0Text.toDoubleOrNull()
        val q1 = q1Text.toDoubleOrNull()
        if (p0 != null && p1 != null && q0 != null && q1 != null && p0 != 0.0 && q0 != 0.0 && p1 != p0) {
            val ed = abs(((q1 - q0) / (p1 - p0)) * (p0 / q0))
            val type = when {
                ed == 0.0 -> "Perfectly Inelastic (Ed = 0)"
                ed < 1.0 -> "Relatively Inelastic (Ed < 1)"
                abs(ed - 1.0) < 0.001 -> "Unitary Elastic (Ed = 1)"
                else -> "Relatively Elastic (Ed > 1)"
            }
            "Ed = %.2f · %s".format(ed, type)
        } else {
            "Enter valid values (P₁ ≠ P₀, P₀ & Q₀ > 0)"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgCharcoal)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceSecondary)
                .border(1.dp, BorderSubtle)
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextMain)
            }
            Column {
                Text("CALCULATION LAB", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text("Numerical Master", style = MaterialTheme.typography.titleLarge, color = TextMain)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(118.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.dp, BorderHighlight, RoundedCornerShape(18.dp))
                ) {
                    Image(
                        painter = painterResource(R.drawable.img_numerical_banner_1797747564118),
                        contentDescription = "Economics numerical banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.horizontalGradient(listOf(BgCharcoal.copy(0.95f), BgCharcoal.copy(0.45f))))
                    )
                    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
                        SectionBadge("Step-by-Step Verified", MintSecondary, EmeraldContainer)
                        Spacer(Modifier.height(6.dp))
                        Text("Master Every Formula", style = MaterialTheme.typography.titleLarge, color = TextMain)
                        Text("Utility · Elasticity · Index Numbers · National Income", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }

            // Live Offline Price Elasticity Checker
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderHighlight, RoundedCornerShape(16.dp)),
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionBadge("Live Offline Elasticity Calculator", SkyInfo, SkyContainer)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(value = p0Text, onValueChange = { p0Text = it }, label = { Text("P (Old ₹)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
                            OutlinedTextField(value = p1Text, onValueChange = { p1Text = it }, label = { Text("P₁ (New ₹)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(value = q0Text, onValueChange = { q0Text = it }, label = { Text("Q (Old)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
                            OutlinedTextField(value = q1Text, onValueChange = { q1Text = it }, label = { Text("Q₁ (New)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
                        }
                        Spacer(Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(EmeraldContainer)
                                .padding(12.dp)
                        ) {
                            Text(edResult, fontFamily = MonoFormulaFamily, color = MintSecondary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { cat ->
                        QuickFilterPill(label = cat, selected = selectedCategory == cat, onClick = { selectedCategory = cat })
                    }
                }
            }

            items(itemsList, key = { it.id }) { num ->
                val saved = state.bookmarkedIds.contains(num.id)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp)),
                    color = SurfaceSecondary,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1f)) {
                                SectionBadge("${num.category} · CH ${num.chapterId.toString().padStart(2, '0')}")
                                Spacer(Modifier.height(6.dp))
                                Text(num.title, style = MaterialTheme.typography.titleMedium, color = TextMain)
                            }
                            BookmarkIconButton(
                                isBookmarked = saved,
                                contentDesc = "Bookmark numerical",
                                onToggle = { onToggleBookmark(num.id, BookmarkType.NUMERICAL, num.chapterId, num.title, num.formula) }
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(BgCharcoal)
                                .border(1.dp, MintSecondary.copy(0.3f), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Text(num.formula, fontFamily = MonoFormulaFamily, color = MintSecondary, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodySmall)
                        }
                        Spacer(Modifier.height(8.dp))
                        num.symbols.forEach { s -> Text("• $s", style = MaterialTheme.typography.bodySmall, color = TextSecondary) }
                        Spacer(Modifier.height(8.dp))
                        Text("When to use: ${num.whenToUse}", style = MaterialTheme.typography.bodySmall, color = TextMain)
                        Spacer(Modifier.height(10.dp))
                        Text("SOLVED EXAMPLE", style = MaterialTheme.typography.labelSmall, color = AmberHighlight)
                        Spacer(Modifier.height(4.dp))
                        Text(num.solvedPrompt, style = MaterialTheme.typography.bodyMedium, color = TextMain)
                        Spacer(Modifier.height(6.dp))
                        num.givenData.forEach { g -> Text("Given: $g", style = MaterialTheme.typography.bodySmall, color = TextSecondary) }
                        Spacer(Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(SurfaceElevated)
                                .padding(12.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                num.calculationSteps.forEachIndexed { idx, step ->
                                    Text("${idx + 1}. $step", fontFamily = MonoFormulaFamily, style = MaterialTheme.typography.bodySmall, color = TextMain)
                                }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("Answer: ${num.finalAnswer}", style = MaterialTheme.typography.titleSmall, color = MintSecondary)
                        Spacer(Modifier.height(6.dp))
                        Text("Common mistake: ${num.commonMistake}", style = MaterialTheme.typography.bodySmall, color = AmberHighlight)

                        if (num.practiceItems.isNotEmpty()) {
                            Spacer(Modifier.height(10.dp))
                            Text("Practice Problems", style = MaterialTheme.typography.labelSmall, color = SkyInfo)
                            num.practiceItems.forEachIndexed { idx, pi ->
                                var showSol by remember(num.id, idx) { mutableStateOf(false) }
                                Spacer(Modifier.height(6.dp))
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .border(1.dp, BorderSubtle, RoundedCornerShape(10.dp)),
                                    color = BgCharcoal
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text("Q${idx + 1}: ${pi.question}", style = MaterialTheme.typography.bodySmall, color = TextMain)
                                        Spacer(Modifier.height(6.dp))
                                        Text(
                                            text = if (showSol) "Hide Solution" else "Show Step-by-Step Solution",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = SkyInfo,
                                            modifier = Modifier.clickable { showSol = !showSol }.padding(vertical = 4.dp)
                                        )
                                        if (showSol) {
                                            pi.solutionSteps.forEach { st ->
                                                Text(st, fontFamily = MonoFormulaFamily, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                            }
                                            Text("Final: ${pi.answer}", style = MaterialTheme.typography.labelLarge, color = MintSecondary)
                                        }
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
