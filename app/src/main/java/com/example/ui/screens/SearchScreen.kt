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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.ContentRepository
import com.example.data.model.SearchResultKind
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.QuickFilterPill
import com.example.ui.components.SectionBadge
import com.example.ui.theme.BgCharcoal
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.MintSecondary
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceSecondary
import com.example.ui.theme.TextMain
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    onBack: () -> Unit,
    onOpenChapter: (Int) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedKind by remember { mutableStateOf<SearchResultKind?>(null) }

    val results = remember(query, selectedKind) {
        ContentRepository.searchOffline(query, selectedKind)
    }

    val popularQueries = listOf("Elasticity", "GDP", "Giffen", "RBI", "Index", "GST", "Monopoly", "Utility", "Entrepot", "Stock")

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
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search definitions, formulas, Q&A…") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = MintSecondary) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = "Clear search", tint = TextSecondary)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
                    .testTag("offline_search_input")
            )
        }

        // Category filters
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickFilterPill("All", selectedKind == null, { selectedKind = null })
            SearchResultKind.entries.forEach { kind ->
                QuickFilterPill(kind.label, selectedKind == kind, { selectedKind = kind })
            }
        }

        if (query.isBlank()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Popular HSC Topics (Instant Offline Search)", style = MaterialTheme.typography.titleSmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    popularQueries.forEach { term ->
                        QuickFilterPill(term, false, { query = term })
                    }
                }
            }
        } else if (results.isEmpty()) {
            Column(modifier = Modifier.padding(16.dp)) {
                EmptyStatePanel(
                    icon = Icons.Filled.Search,
                    title = "No matches for \"$query\"",
                    description = "Try searching for demand, elasticity, utility, national income, RBI, budget, or foreign trade."
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text("${results.size} offline result(s)", style = MaterialTheme.typography.labelSmall, color = MintSecondary)
                }
                items(results, key = { "${it.kind.name}_${it.id}" }) { res ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
                            .clickable { onOpenChapter(res.chapterId) },
                        color = SurfaceSecondary,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                SectionBadge(res.kind.label, MintSecondary, EmeraldContainer)
                                SectionBadge(res.subtitle, TextSecondary, SurfaceElevated)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(res.title, style = MaterialTheme.typography.titleSmall, color = TextMain)
                            Spacer(Modifier.height(3.dp))
                            Text(res.snippet, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                item { Spacer(Modifier.height(12.dp)) }
            }
        }
    }
}
