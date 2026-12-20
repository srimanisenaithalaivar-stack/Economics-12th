package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.content.ContentRepository
import com.example.data.model.EconomicDiagram
import com.example.ui.components.DiagramZoomDialog
import com.example.ui.components.EconomicDiagramCard
import com.example.ui.components.QuickFilterPill
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain

@Composable
fun DiagramLibraryScreen(onBack: () -> Unit) {
    val chaptersWithDiagrams = remember {
        ContentRepository.allDiagrams.map { it.chapterId }.distinct().sorted()
    }
    var selectedChapter by remember { mutableIntStateOf(0) }
    var zoomedDiagram by remember { mutableStateOf<EconomicDiagram?>(null) }

    val filtered = remember(selectedChapter) {
        if (selectedChapter == 0) ContentRepository.allDiagrams
        else ContentRepository.allDiagrams.filter { it.chapterId == selectedChapter }
    }

    if (zoomedDiagram != null) {
        DiagramZoomDialog(diagram = zoomedDiagram!!, onDismiss = { zoomedDiagram = null })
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
                Text("VISUAL MASTER", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                Text("Diagram Library (${ContentRepository.allDiagrams.size})", style = MaterialTheme.typography.titleLarge, color = TextMain)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickFilterPill("All (16)", selectedChapter == 0, { selectedChapter = 0 })
            chaptersWithDiagrams.forEach { chId ->
                QuickFilterPill("CH ${chId.toString().padStart(2, '0')}", selectedChapter == chId, { selectedChapter = chId })
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(filtered, key = { it.id }) { diag ->
                EconomicDiagramCard(diagram = diag, onEnlarge = { zoomedDiagram = diag })
            }
            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}
