package com.personal.algovisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.personal.algovisualizer.core.model.PlaybackState
import com.personal.algovisualizer.core.model.VisualizerControlEvent
import com.personal.algovisualizer.core.model.VisualizerState

@Composable
fun ControlPanel(
    state: VisualizerState,
    onEvent: (VisualizerControlEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Fixed height Status and Step info row (prevents ControlPanel height from changing dynamically)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = state.statusMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    if (state.totalSteps > 0) {
                        Text(
                            text = "Step: ${state.currentStep}/${state.totalSteps}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            // Playback controls row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { onEvent(VisualizerControlEvent.RandomizeInput) }) {
                    Icon(
                        imageVector = Icons.Default.Shuffle,
                        contentDescription = "Randomize Input"
                    )
                }

                IconButton(onClick = { onEvent(VisualizerControlEvent.Reset) }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Reset"
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                IconButton(
                    onClick = { onEvent(VisualizerControlEvent.StepBackward) },
                    enabled = state.currentStep > 0 && state.playbackState != PlaybackState.RUNNING
                ) {
                    Icon(
                        imageVector = Icons.Default.FastRewind,
                        contentDescription = "Step Backward"
                    )
                }

                val isRunning = state.playbackState == PlaybackState.RUNNING
                IconButton(
                    onClick = {
                        if (isRunning) {
                            onEvent(VisualizerControlEvent.Pause)
                        } else {
                            onEvent(VisualizerControlEvent.Play)
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (isRunning) "Pause" else "Play"
                    )
                }

                IconButton(
                    onClick = { onEvent(VisualizerControlEvent.StepForward) },
                    enabled = state.currentStep < state.totalSteps && state.playbackState != PlaybackState.RUNNING
                ) {
                    Icon(
                        imageVector = Icons.Default.FastForward,
                        contentDescription = "Step Forward"
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            // Speed slider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Speed",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(end = 4.dp)
                )
                Slider(
                    value = (1050L - state.speedMs).toFloat(),
                    onValueChange = { newSpeed ->
                        val speedMs = (1050L - newSpeed.toLong()).coerceIn(50L, 1000L)
                        onEvent(VisualizerControlEvent.ChangeSpeed(speedMs))
                    },
                    valueRange = 50f..1000f,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${state.speedMs}ms",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}
