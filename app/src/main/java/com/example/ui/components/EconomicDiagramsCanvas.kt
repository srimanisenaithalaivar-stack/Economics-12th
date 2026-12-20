package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.DiagramType
import com.example.data.model.EconomicDiagram
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.MonoFormulaFamily
import com.example.ui.theme.SkyInfo
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@Composable
fun EconomicDiagramCard(
    diagram: EconomicDiagram,
    onEnlarge: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp)),
        color = SurfaceSecondary,
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "CH ${diagram.chapterId.toString().padStart(2, '0')} · ACCURATE DIAGRAM",
                        style = MaterialTheme.typography.labelSmall,
                        color = MintSecondary
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = diagram.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextMain
                    )
                }
                IconButton(onClick = onEnlarge) {
                    Icon(
                        imageVector = Icons.Filled.Fullscreen,
                        contentDescription = "Enlarge diagram",
                        tint = MintSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = diagram.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(BgCharcoal)
                    .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
                    .padding(10.dp)
            ) {
                EconomicDiagramCanvas(
                    diagramType = diagram.type,
                    modifier = Modifier
                        .fillMaxSize()
                        .semantics { contentDescription = diagram.title }
                )
            }

            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Y: ${diagram.yAxisLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "X: ${diagram.xAxisLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = diagram.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceElevated)
                    .border(1.dp, BorderHighlight, RoundedCornerShape(10.dp))
                    .padding(10.dp)
            ) {
                Text(
                    text = "Key takeaway: ${diagram.keyTakeaway}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MintSecondary
                )
            }
        }
    }
}

@Composable
fun DiagramZoomDialog(
    diagram: EconomicDiagram,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(BgCharcoal),
            color = BgCharcoal
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = diagram.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextMain
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Filled.ZoomIn,
                                contentDescription = null,
                                tint = MintSecondary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "Pinch to zoom · Drag to inspect labels",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            Icons.Filled.Close,
                            contentDescription = "Close zoomed diagram",
                            tint = TextMain
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .background(SurfaceSecondary)
                        .border(1.dp, BorderSubtle, RoundedCornerShape(18.dp))
                        .pointerInput(Unit) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val nextScale = (scale * zoom).coerceIn(1f, 3f)
                                scale = nextScale
                                offset = if (nextScale > 1f) {
                                    Offset(
                                        (offset.x + pan.x).coerceIn(-300f, 300f),
                                        (offset.y + pan.y).coerceIn(-300f, 300f)
                                    )
                                } else Offset.Zero
                            }
                        }
                        .padding(16.dp)
                ) {
                    EconomicDiagramCanvas(
                        diagramType = diagram.type,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            )
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    text = diagram.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Y-Axis: ${diagram.yAxisLabel}   •   X-Axis: ${diagram.xAxisLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MintSecondary
                )
            }
        }
    }
}

@Composable
fun EconomicDiagramCanvas(
    diagramType: DiagramType,
    modifier: Modifier = Modifier
) {
    val measurer = rememberTextMeasurer()
    val labelStyle = remember {
        TextStyle(
            fontFamily = MonoFormulaFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            color = TextSecondary
        )
    }
    val accentStyle = remember {
        TextStyle(
            fontFamily = MonoFormulaFamily,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MintSecondary
        )
    }
    val amberStyle = remember {
        TextStyle(
            fontFamily = MonoFormulaFamily,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = AmberHighlight
        )
    }
    val coralStyle = remember {
        TextStyle(
            fontFamily = MonoFormulaFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = CoralAlert
        )
    }
    val skyStyle = remember {
        TextStyle(
            fontFamily = MonoFormulaFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = SkyInfo
        )
    }

    Canvas(modifier = modifier) {
        val padL = 34f
        val padR = 20f
        val padT = 18f
        val padB = 28f
        val w = (size.width - padL - padR).coerceAtLeast(80f)
        val h = (size.height - padT - padB).coerceAtLeast(80f)
        val ox = padL
        val oy = padT + h

        fun pt(nx: Float, ny: Float) = Offset(ox + nx * w, oy - ny * h)

        when (diagramType) {
            DiagramType.UTILITY_TU_MU -> {
                val baseOy = padT + h * 0.78f
                fun uPt(nx: Float, ny: Float) = Offset(ox + nx * w, baseOy - ny * (h * 0.72f))
                drawGridAndAxes(ox, baseOy, padT, padL + w, padR, "0", "Units", "Utils", measurer, labelStyle, zeroOffset = true)
                // TU Curve
                val tuPath = Path().apply {
                    moveTo(uPt(0.08f, 0.30f).x, uPt(0.08f, 0.30f).y)
                    lineTo(uPt(0.22f, 0.56f).x, uPt(0.22f, 0.56f).y)
                    lineTo(uPt(0.38f, 0.76f).x, uPt(0.38f, 0.76f).y)
                    lineTo(uPt(0.54f, 0.90f).x, uPt(0.54f, 0.90f).y)
                    lineTo(uPt(0.68f, 0.97f).x, uPt(0.68f, 0.97f).y)
                    lineTo(uPt(0.80f, 0.97f).x, uPt(0.80f, 0.97f).y)
                    lineTo(uPt(0.94f, 0.88f).x, uPt(0.94f, 0.88f).y)
                }
                drawPath(tuPath, MintSecondary, style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                // MU Curve crossing zero at unit 6 (0.80)
                drawLine(AmberHighlight, uPt(0.08f, 0.30f), uPt(0.94f, -0.18f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                // Vertical satiety drop line
                drawDashed(uPt(0.80f, 0.97f), uPt(0.80f, 0f), BorderHighlight)
                drawCircle(TextMain, 6f, uPt(0.80f, 0.97f))
                drawCircle(AmberHighlight, 6f, uPt(0.80f, 0f))
                drawLabel(measurer, "TU (max)", accentStyle, uPt(0.62f, 1.07f))
                drawLabel(measurer, "MU", amberStyle, uPt(0.18f, 0.28f))
                drawLabel(measurer, "Satiety (MU=0)", amberStyle, Offset(uPt(0.55f, -0.05f).x, baseOy + 4f))
                drawLabel(measurer, "Disutility", coralStyle, Offset(uPt(0.79f, -0.25f).x, baseOy + 18f))
            }

            DiagramType.DEMAND_CURVE -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty (kg)")
                drawLine(MintSecondary, pt(0.16f, 0.88f), pt(0.86f, 0.16f), strokeWidth = 5f, cap = StrokeCap.Round)
                listOf(0.16f to 0.88f, 0.34f to 0.70f, 0.52f to 0.52f, 0.70f to 0.34f, 0.86f to 0.16f).forEach { (x, y) ->
                    drawDashed(pt(0f, y), pt(x, y), BorderSubtle)
                    drawDashed(pt(x, y), pt(x, 0f), BorderSubtle)
                    drawCircle(MintSecondary, 5f, pt(x, y))
                }
                drawLabel(measurer, "D", accentStyle, pt(0.12f, 0.95f))
                drawLabel(measurer, "D", accentStyle, pt(0.88f, 0.19f))
                drawLabel(measurer, "50", labelStyle, Offset(ox - 24f, pt(0f, 0.92f).y))
                drawLabel(measurer, "10", labelStyle, Offset(ox - 24f, pt(0f, 0.20f).y))
                drawLabel(measurer, "1", labelStyle, Offset(pt(0.15f, 0f).x, oy + 4f))
                drawLabel(measurer, "5", labelStyle, Offset(pt(0.85f, 0f).x, oy + 4f))
            }

            DiagramType.MARKET_DEMAND -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                drawLine(SkyInfo, pt(0.08f, 0.82f), pt(0.26f, 0.18f), strokeWidth = 3.5f, cap = StrokeCap.Round)
                drawLine(AmberHighlight, pt(0.18f, 0.82f), pt(0.45f, 0.18f), strokeWidth = 3.5f, cap = StrokeCap.Round)
                drawLine(MintSecondary, pt(0.32f, 0.82f), pt(0.90f, 0.18f), strokeWidth = 5.5f, cap = StrokeCap.Round)
                drawDashed(pt(0f, 0.50f), pt(0.61f, 0.50f), BorderHighlight)
                drawLabel(measurer, "Da", skyStyle, pt(0.04f, 0.90f))
                drawLabel(measurer, "Db", amberStyle, pt(0.17f, 0.90f))
                drawLabel(measurer, "Dm (A+B)", accentStyle, pt(0.34f, 0.90f))
            }

            DiagramType.VARIATION_DEMAND -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                drawLine(MintSecondary, pt(0.18f, 0.90f), pt(0.85f, 0.14f), strokeWidth = 5f, cap = StrokeCap.Round)
                val pMid = pt(0.50f, 0.54f)
                val pUp = pt(0.31f, 0.75f)
                val pDn = pt(0.70f, 0.31f)
                drawDashed(pt(0f, 0.54f), pMid, BorderSubtle)
                drawDashed(pt(0f, 0.75f), pUp, BorderSubtle)
                drawDashed(pt(0f, 0.31f), pDn, BorderSubtle)
                drawCircle(TextMain, 6f, pMid)
                drawCircle(CoralAlert, 6f, pUp)
                drawCircle(MintSecondary, 6f, pDn)
                drawLabel(measurer, "Contraction ↑", coralStyle, pt(0.34f, 0.82f))
                drawLabel(measurer, "a", labelStyle, Offset(pMid.x + 8f, pMid.y - 12f))
                drawLabel(measurer, "Expansion ↓", accentStyle, pt(0.54f, 0.24f))
            }

            DiagramType.CHANGE_DEMAND -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                drawLine(CoralAlert, pt(0.10f, 0.84f), pt(0.45f, 0.16f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawLine(TextMain, pt(0.30f, 0.84f), pt(0.66f, 0.16f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawLine(MintSecondary, pt(0.52f, 0.84f), pt(0.88f, 0.16f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawDashed(pt(0f, 0.50f), pt(0.70f, 0.50f), BorderHighlight)
                drawLabel(measurer, "D₂ (Dec)", coralStyle, pt(0.06f, 0.94f))
                drawLabel(measurer, "DD", labelStyle, pt(0.28f, 0.94f))
                drawLabel(measurer, "D₁ (Inc)", accentStyle, pt(0.50f, 0.94f))
                drawLabel(measurer, "←", coralStyle, pt(0.34f, 0.56f))
                drawLabel(measurer, "→", accentStyle, pt(0.55f, 0.56f))
            }

            DiagramType.ELASTICITY_TYPES -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                // Ed = 0 (Vertical)
                drawLine(CoralAlert, pt(0.20f, 0.90f), pt(0.20f, 0.06f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawLabel(measurer, "Ed=0", coralStyle, pt(0.13f, 0.97f))
                // Ed = infinity (Horizontal)
                drawLine(SkyInfo, pt(0.08f, 0.72f), pt(0.92f, 0.72f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawLabel(measurer, "Ed=∞", skyStyle, pt(0.78f, 0.80f))
                // Ed < 1 (Steep)
                drawLine(AmberHighlight, pt(0.38f, 0.90f), pt(0.54f, 0.08f), strokeWidth = 4f, cap = StrokeCap.Round)
                drawLabel(measurer, "Ed<1", amberStyle, pt(0.38f, 0.96f))
                // Ed > 1 (Flat)
                drawLine(MintSecondary, pt(0.10f, 0.52f), pt(0.92f, 0.24f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawLabel(measurer, "Ed>1", accentStyle, pt(0.75f, 0.36f))
                // Ed = 1 (Rectangular Hyperbola)
                val hyper = Path().apply {
                    moveTo(pt(0.34f, 0.86f).x, pt(0.34f, 0.86f).y)
                    quadraticTo(pt(0.42f, 0.36f).x, pt(0.42f, 0.36f).y, pt(0.88f, 0.14f).x, pt(0.88f, 0.14f).y)
                }
                drawPath(hyper, TextMain, style = Stroke(width = 3.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))))
                drawLabel(measurer, "Ed=1", labelStyle, pt(0.72f, 0.18f))
            }

            DiagramType.GEOMETRIC_ELASTICITY -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                val a = pt(0.06f, 0.90f)
                val b = pt(0.88f, 0.06f)
                drawLine(MintSecondary, a, b, strokeWidth = 5f, cap = StrokeCap.Round)
                val points = listOf(
                    Triple(0.06f, 0.90f, "A: Ed=∞"),
                    Triple(0.265f, 0.69f, "P₂: Ed>1"),
                    Triple(0.47f, 0.48f, "M: Ed=1"),
                    Triple(0.675f, 0.27f, "P₁: Ed<1"),
                    Triple(0.88f, 0.06f, "B: Ed=0")
                )
                points.forEach { (nx, ny, text) ->
                    val p = pt(nx, ny)
                    drawCircle(AmberHighlight, 6f, p)
                    drawLabel(measurer, text, accentStyle, Offset(p.x + 10f, p.y - 12f))
                }
            }

            DiagramType.SUPPLY_CURVE -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty Supplied")
                drawLine(EmeraldPrimary, pt(0.14f, 0.18f), pt(0.86f, 0.88f), strokeWidth = 5f, cap = StrokeCap.Round)
                listOf(0.14f to 0.18f, 0.32f to 0.355f, 0.50f to 0.53f, 0.68f to 0.705f, 0.86f to 0.88f).forEach { (x, y) ->
                    drawDashed(pt(0f, y), pt(x, y), BorderSubtle)
                    drawDashed(pt(x, y), pt(x, 0f), BorderSubtle)
                    drawCircle(MintSecondary, 5f, pt(x, y))
                }
                drawLabel(measurer, "S", accentStyle, pt(0.09f, 0.22f))
                drawLabel(measurer, "S", accentStyle, pt(0.88f, 0.92f))
            }

            DiagramType.LABOUR_SUPPLY_EXCEPTION -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Wage ₹/hr", "Hours")
                val path = Path().apply {
                    moveTo(pt(0.24f, 0.16f).x, pt(0.24f, 0.16f).y)
                    quadraticTo(pt(0.76f, 0.42f).x, pt(0.76f, 0.42f).y, pt(0.68f, 0.58f).x, pt(0.68f, 0.58f).y)
                    quadraticTo(pt(0.56f, 0.76f).x, pt(0.56f, 0.76f).y, pt(0.42f, 0.90f).x, pt(0.42f, 0.90f).y)
                }
                drawPath(path, AmberHighlight, style = Stroke(width = 5f, cap = StrokeCap.Round))
                drawDashed(pt(0f, 0.58f), pt(0.68f, 0.58f), BorderHighlight)
                drawCircle(MintSecondary, 6f, pt(0.68f, 0.58f))
                drawLabel(measurer, "W₂ (Peak)", accentStyle, pt(0.70f, 0.63f))
                drawLabel(measurer, "← Leisure preferred", coralStyle, pt(0.22f, 0.92f))
            }

            DiagramType.VARIATION_CHANGE_SUPPLY -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                drawLine(TextMain, pt(0.12f, 0.20f), pt(0.60f, 0.86f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawLine(MintSecondary, pt(0.36f, 0.20f), pt(0.84f, 0.86f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawDashed(pt(0f, 0.53f), pt(0.60f, 0.53f), BorderHighlight)
                drawCircle(AmberHighlight, 6f, pt(0.36f, 0.53f))
                drawCircle(MintSecondary, 6f, pt(0.50f, 0.72f))
                drawLabel(measurer, "SS", labelStyle, pt(0.56f, 0.94f))
                drawLabel(measurer, "S₁S₁ (Shift →)", accentStyle, pt(0.65f, 0.94f))
                drawLabel(measurer, "Exp. ↑", amberStyle, pt(0.34f, 0.74f))
            }

            DiagramType.MARKET_EQUILIBRIUM -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price ₹", "Qty")
                drawLine(SkyInfo, pt(0.14f, 0.88f), pt(0.86f, 0.16f), strokeWidth = 5f, cap = StrokeCap.Round)
                drawLine(MintSecondary, pt(0.14f, 0.16f), pt(0.86f, 0.88f), strokeWidth = 5f, cap = StrokeCap.Round)
                val eq = pt(0.50f, 0.52f)
                drawDashed(pt(0f, 0.52f), eq, AmberHighlight)
                drawDashed(eq, pt(0.50f, 0f), AmberHighlight)
                drawCircle(AmberHighlight, 7.5f, eq)
                drawLabel(measurer, "DD", skyStyle, pt(0.86f, 0.22f))
                drawLabel(measurer, "SS", accentStyle, pt(0.86f, 0.92f))
                drawLabel(measurer, "E (₹300)", amberStyle, Offset(eq.x + 12f, eq.y - 10f))
                drawLabel(measurer, "Surplus (SS>DD)", coralStyle, pt(0.32f, 0.86f))
                drawLabel(measurer, "Shortage (DD>SS)", amberStyle, pt(0.30f, 0.20f))
            }

            DiagramType.PERFECT_COMPETITION_AR_MR -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price/Rev", "Output")
                drawLine(MintSecondary, pt(0.05f, 0.58f), pt(0.92f, 0.58f), strokeWidth = 5.5f, cap = StrokeCap.Round)
                drawLabel(measurer, "P = AR = MR (Horizontal)", accentStyle, pt(0.28f, 0.69f))
                drawLabel(measurer, "₹P", labelStyle, Offset(ox - 24f, pt(0f, 0.61f).y))
            }

            DiagramType.MONOPOLY_AR_MR -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Price/Rev", "Output")
                drawLine(MintSecondary, pt(0.08f, 0.88f), pt(0.90f, 0.14f), strokeWidth = 5f, cap = StrokeCap.Round)
                drawLine(AmberHighlight, pt(0.08f, 0.88f), pt(0.52f, 0.08f), strokeWidth = 4.5f, cap = StrokeCap.Round)
                drawLabel(measurer, "AR = DD", accentStyle, pt(0.68f, 0.42f))
                drawLabel(measurer, "MR (Steeper)", amberStyle, pt(0.24f, 0.34f))
            }

            DiagramType.CIRCULAR_FLOW -> {
                val boxW = w * 0.30f
                val boxH = h * 0.30f
                val leftBox = Offset(ox + w * 0.04f, padT + h * 0.35f)
                val rightBox = Offset(ox + w * 0.66f, padT + h * 0.35f)
                drawRoundRect(SurfaceElevated, leftBox, Size(boxW, boxH), CornerRadius(14f, 14f))
                drawRoundRect(BorderHighlight, leftBox, Size(boxW, boxH), CornerRadius(14f, 14f), style = Stroke(2.5f))
                drawRoundRect(SurfaceElevated, rightBox, Size(boxW, boxH), CornerRadius(14f, 14f))
                drawRoundRect(MintSecondary, rightBox, Size(boxW, boxH), CornerRadius(14f, 14f), style = Stroke(2.5f))

                drawLabel(measurer, "HOUSEHOLDS", accentStyle, Offset(leftBox.x + 10f, leftBox.y + boxH * 0.36f))
                drawLabel(measurer, "FIRMS", accentStyle, Offset(rightBox.x + 28f, rightBox.y + boxH * 0.36f))

                val topStart = Offset(leftBox.x + boxW * 0.7f, leftBox.y)
                val topEnd = Offset(rightBox.x + boxW * 0.3f, rightBox.y)
                val topCurve = Path().apply {
                    moveTo(topStart.x, topStart.y)
                    quadraticTo((topStart.x + topEnd.x) / 2, padT + 2f, topEnd.x, topEnd.y)
                }
                drawPath(topCurve, MintSecondary, style = Stroke(4f, cap = StrokeCap.Round))
                drawLabel(measurer, "Factors → / Spending →", accentStyle, Offset(ox + w * 0.25f, padT + 6f))

                val botStart = Offset(rightBox.x + boxW * 0.3f, rightBox.y + boxH)
                val botEnd = Offset(leftBox.x + boxW * 0.7f, leftBox.y + boxH)
                val botCurve = Path().apply {
                    moveTo(botStart.x, botStart.y)
                    quadraticTo((botStart.x + botEnd.x) / 2, padT + h - 4f, botEnd.x, botEnd.y)
                }
                drawPath(botCurve, AmberHighlight, style = Stroke(4f, cap = StrokeCap.Round))
                drawLabel(measurer, "← Goods / ← Rent,Wages,Profit", amberStyle, Offset(ox + w * 0.16f, padT + h - 18f))
            }

            DiagramType.PUBLIC_BUDGET_BARS -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "% Share", "Account")
                val bars = listOf(
                    Triple(0.14f, 0.72f, "Tax Rev" to MintSecondary),
                    Triple(0.34f, 0.26f, "Non-Tax" to SkyInfo),
                    Triple(0.56f, 0.68f, "Rev Exp" to AmberHighlight),
                    Triple(0.76f, 0.44f, "Cap Exp" to EmeraldPrimary)
                )
                val bw = w * 0.13f
                bars.forEach { (nx, nh, meta) ->
                    val top = oy - nh * h
                    drawRoundRect(
                        color = meta.second,
                        topLeft = Offset(ox + nx * w, top),
                        size = Size(bw, oy - top),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    drawLabel(measurer, meta.first, labelStyle, Offset(ox + (nx - 0.01f) * w, oy + 5f))
                }
            }

            DiagramType.FOREIGN_TRADE_BALANCE -> {
                drawAxes(ox, oy, padT, ox + w, measurer, labelStyle, "Index", "Scenario")
                val groups = listOf(
                    Triple(0.14f, 0.78f to 0.50f, "Surplus"),
                    Triple(0.45f, 0.62f to 0.62f, "Balanced"),
                    Triple(0.76f, 0.48f to 0.80f, "Deficit")
                )
                val bw = w * 0.08f
                groups.forEach { (nx, pair, lbl) ->
                    val xTop = oy - pair.first * h
                    val mTop = oy - pair.second * h
                    drawRoundRect(MintSecondary, Offset(ox + nx * w, xTop), Size(bw, oy - xTop), CornerRadius(6f, 6f))
                    drawRoundRect(CoralAlert, Offset(ox + nx * w + bw + 5f, mTop), Size(bw, oy - mTop), CornerRadius(6f, 6f))
                    drawLabel(measurer, lbl, labelStyle, Offset(ox + nx * w, oy + 5f))
                }
                drawLabel(measurer, "X=Exports", accentStyle, pt(0.06f, 0.96f))
                drawLabel(measurer, "M=Imports", coralStyle, pt(0.32f, 0.96f))
            }
        }
    }
}

private fun DrawScope.drawAxes(
    ox: Float,
    oy: Float,
    top: Float,
    right: Float,
    measurer: TextMeasurer,
    style: TextStyle,
    yLabel: String,
    xLabel: String
) {
    drawLine(BorderSubtle, Offset(ox, top + (oy - top) * 0.25f), Offset(right, top + (oy - top) * 0.25f), 1.5f)
    drawLine(BorderSubtle, Offset(ox, top + (oy - top) * 0.50f), Offset(right, top + (oy - top) * 0.50f), 1.5f)
    drawLine(BorderSubtle, Offset(ox, top + (oy - top) * 0.75f), Offset(right, top + (oy - top) * 0.75f), 1.5f)
    // Y axis
    drawLine(TextSecondary, Offset(ox, top), Offset(ox, oy), strokeWidth = 2.5f, cap = StrokeCap.Round)
    // X axis
    drawLine(TextSecondary, Offset(ox, oy), Offset(right, oy), strokeWidth = 2.5f, cap = StrokeCap.Round)
    drawLabel(measurer, yLabel, style, Offset(ox + 6f, top - 2f))
    drawLabel(measurer, xLabel, style, Offset(right - 44f, oy - 16f))
}

private fun DrawScope.drawGridAndAxes(
    ox: Float,
    zeroY: Float,
    top: Float,
    right: Float,
    @Suppress("UNUSED_PARAMETER") padR: Float,
    zeroLabel: String,
    xLabel: String,
    yLabel: String,
    measurer: TextMeasurer,
    style: TextStyle,
    zeroOffset: Boolean = false
) {
    drawLine(BorderSubtle, Offset(ox, top + (zeroY - top) * 0.35f), Offset(right, top + (zeroY - top) * 0.35f), 1.2f)
    drawLine(BorderSubtle, Offset(ox, top + (zeroY - top) * 0.70f), Offset(right, top + (zeroY - top) * 0.70f), 1.2f)
    drawLine(TextSecondary, Offset(ox, top), Offset(ox, size.height - 8f), strokeWidth = 2.5f)
    drawLine(TextSecondary, Offset(ox, zeroY), Offset(right, zeroY), strokeWidth = 2.5f)
    drawLabel(measurer, yLabel, style, Offset(ox + 6f, top - 2f))
    drawLabel(measurer, xLabel, style, Offset(right - 34f, zeroY + 4f))
    if (zeroOffset) {
        drawLabel(measurer, zeroLabel, style, Offset(ox - 14f, zeroY - 6f))
    }
}

private fun DrawScope.drawDashed(start: Offset, end: Offset, color: Color) {
    drawLine(
        color = color,
        start = start,
        end = end,
        strokeWidth = 2f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )
}

private fun DrawScope.drawLabel(
    measurer: TextMeasurer,
    text: String,
    style: TextStyle,
    topLeft: Offset
) {
    val result = measurer.measure(text, style)
    val clampedX = topLeft.x.coerceIn(0f, (size.width - result.size.width).coerceAtLeast(0f))
    val clampedY = topLeft.y.coerceIn(0f, (size.height - result.size.height).coerceAtLeast(0f))
    drawText(result, topLeft = Offset(clampedX, clampedY))
}
