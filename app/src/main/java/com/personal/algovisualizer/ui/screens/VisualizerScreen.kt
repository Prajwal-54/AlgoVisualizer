package com.personal.algovisualizer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.personal.algovisualizer.core.model.AlgorithmCategory
import com.personal.algovisualizer.core.model.AlgorithmInfo
import com.personal.algovisualizer.core.model.VisualizerState
import com.personal.algovisualizer.ui.components.AlgorithmHeader
import com.personal.algovisualizer.ui.components.ControlPanel
import com.personal.algovisualizer.ui.components.SortingVisualizerCanvas
import com.personal.algovisualizer.ui.screens.sorting.SortingAlgorithmType
import com.personal.algovisualizer.ui.screens.sorting.SortingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisualizerScreen(
    category: AlgorithmCategory,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (category == AlgorithmCategory.SORTING) {
        val viewModel: SortingViewModel = viewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = uiState.selectedAlgorithm.info.name) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
            modifier = modifier
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Algorithm selector chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SortingAlgorithmType.entries.forEach { algorithmType ->
                        FilterChip(
                            selected = uiState.selectedAlgorithm == algorithmType,
                            onClick = { viewModel.selectAlgorithm(algorithmType) },
                            label = { Text(algorithmType.info.name) }
                        )
                    }
                }

                AlgorithmHeader(info = uiState.selectedAlgorithm.info)

                uiState.currentStep?.let { step ->
                    SortingVisualizerCanvas(
                        step = step,
                        modifier = Modifier.weight(1f)
                    )
                }

                ControlPanel(
                    state = uiState.visualizerState,
                    onEvent = viewModel::onEvent
                )
            }
        }
    } else {
        val info = AlgorithmInfo(
            id = "demo",
            name = "${category.displayName} Visualizer",
            category = category,
            description = "Select or configure an algorithm to begin step-by-step interactive visualization.",
            timeComplexityBest = "O(1)",
            timeComplexityAverage = "O(N)",
            timeComplexityWorst = "O(N²)",
            spaceComplexity = "O(1)"
        )

        val visualizerState = VisualizerState(
            statusMessage = "Select algorithm"
        )

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = category.displayName) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
            modifier = modifier
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                AlgorithmHeader(info = info)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Visualization Canvas\n\nAlgorithms for ${category.displayName} will be displayed here.",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                ControlPanel(
                    state = visualizerState,
                    onEvent = { _ -> }
                )
            }
        }
    }
}
