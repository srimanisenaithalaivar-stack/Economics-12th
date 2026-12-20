package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DataSchedule
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicFormula
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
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
fun SectionBadge(
    label: String,
    color: Color = MintSecondary,
    bgColor: Color = EmeraldContainer,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .border(1.dp, color.copy(alpha = 0.25f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}

@Composable
fun BookmarkIconButton(
    isBookmarked: Boolean,
    contentDesc: String,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onToggle,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = contentDesc,
            tint = if (isBookmarked) AmberHighlight else TextSecondary,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
fun ProgressRing(
    percent: Int,
    size: Dp = 74.dp,
    strokeWidth: Dp = 7.dp,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(
            progress = { 1f },
            modifier = Modifier.size(size),
            color = SurfaceElevated,
            strokeWidth = strokeWidth,
            strokeCap = StrokeCap.Round
        )
        CircularProgressIndicator(
            progress = { (percent.coerceIn(0, 100) / 100f) },
            modifier = Modifier.size(size),
            color = MintSecondary,
            strokeWidth = strokeWidth,
            strokeCap = StrokeCap.Round
        )
        Text(
            text = "$percent%",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = MonoFormulaFamily),
            color = TextMain,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FormulaBlockCard(
    formula: EconomicFormula,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BorderHighlight, RoundedCornerShape(16.dp)),
        color = SurfaceSecondary,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    SectionBadge("Formula · CH ${formula.chapterId.toString().padStart(2, '0')}")
                    Spacer(Modifier.height(6.dp))
                    Text(formula.title, style = MaterialTheme.typography.titleMedium, color = TextMain)
                }
                BookmarkIconButton(isBookmarked, "Bookmark formula", onToggleBookmark)
            }
            Spacer(Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(BgCharcoal)
                    .border(1.dp, EmeraldPrimary.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                    .padding(14.dp)
            ) {
                Text(
                    text = formula.expression,
                    fontFamily = MonoFormulaFamily,
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = MintSecondary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            if (formula.symbols.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                formula.symbols.forEach { sym ->
                    Text("• $sym", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "When to use: ${formula.whenToUse}",
                style = MaterialTheme.typography.bodySmall,
                color = TextMain
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Avoid mistake: ${formula.commonMistake}",
                style = MaterialTheme.typography.bodySmall,
                color = AmberHighlight
            )
        }
    }
}

@Composable
fun ScheduleTableCard(schedule: DataSchedule, modifier: Modifier = Modifier) {
    val scroll = rememberScrollState()
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
        color = SurfaceSecondary,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(schedule.title, style = MaterialTheme.typography.titleMedium, color = TextMain)
            Spacer(Modifier.height(2.dp))
            Text(schedule.caption, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            Spacer(Modifier.height(12.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, BorderSubtle, RoundedCornerShape(12.dp))
                    .horizontalScroll(scroll)
            ) {
                Row(
                    modifier = Modifier
                        .background(EmeraldContainer)
                        .padding(vertical = 10.dp, horizontal = 12.dp)
                ) {
                    schedule.headers.forEach { h ->
                        Text(
                            text = h,
                            style = MaterialTheme.typography.labelLarge,
                            color = MintSecondary,
                            modifier = Modifier.width(116.dp),
                            maxLines = 2
                        )
                    }
                }
                schedule.rows.forEachIndexed { idx, row ->
                    Row(
                        modifier = Modifier
                            .background(if (idx % 2 == 0) BgCharcoal else SurfaceElevated)
                            .padding(vertical = 9.dp, horizontal = 12.dp)
                    ) {
                        row.forEach { cell ->
                            Text(
                                text = cell,
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = MonoFormulaFamily),
                                color = TextMain,
                                modifier = Modifier.width(116.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DifferenceTableCard(
    diff: DifferenceItem,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                Column(modifier = Modifier.weight(1f)) {
                    SectionBadge("Distinguish · CH ${diff.chapterId.toString().padStart(2, '0')}", AmberHighlight, AmberContainer)
                    Spacer(Modifier.height(6.dp))
                    Text(diff.title, style = MaterialTheme.typography.titleMedium, color = TextMain)
                }
                BookmarkIconButton(isBookmarked, "Bookmark comparison", onToggleBookmark)
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
                    .background(EmeraldContainer)
                    .padding(10.dp)
            ) {
                Text(diff.leftHeader, style = MaterialTheme.typography.labelLarge, color = MintSecondary, modifier = Modifier.weight(1f))
                Spacer(Modifier.width(8.dp))
                Text(diff.rightHeader, style = MaterialTheme.typography.labelLarge, color = MintSecondary, modifier = Modifier.weight(1f))
            }
            diff.rows.forEachIndexed { idx, (basis, left, right) ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (idx % 2 == 0) BgCharcoal else SurfaceElevated)
                        .padding(horizontal = 10.dp, vertical = 9.dp)
                ) {
                    Text(
                        text = basis.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = AmberHighlight
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(left, style = MaterialTheme.typography.bodySmall, color = TextMain, modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(10.dp))
                        Text(right, style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyStatePanel(
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(SurfaceSecondary)
            .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp))
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(EmeraldContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = MintSecondary, modifier = Modifier.size(28.dp))
        }
        Spacer(Modifier.height(14.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, color = TextMain)
        Spacer(Modifier.height(6.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Composable
fun QuickFilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        color = if (selected) EmeraldPrimary else SurfaceElevated,
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (selected) MintSecondary.copy(alpha = 0.5f) else BorderSubtle
        )
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 12.dp), // Ensures tall comfortable target
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) BgCharcoal else TextMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun MetricChipBox(
    label: String,
    value: String,
    accent: Color = MintSecondary,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceSecondary)
            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MonoFormulaFamily),
            color = accent,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
