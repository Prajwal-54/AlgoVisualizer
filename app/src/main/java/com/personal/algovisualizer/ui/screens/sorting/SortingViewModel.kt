package com.personal.algovisualizer.ui.screens.sorting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.personal.algovisualizer.core.algorithm.sorting.BubbleSort
import com.personal.algovisualizer.core.algorithm.sorting.BubbleSortInfo
import com.personal.algovisualizer.core.algorithm.sorting.InsertionSort
import com.personal.algovisualizer.core.algorithm.sorting.InsertionSortInfo
import com.personal.algovisualizer.core.algorithm.sorting.SortingStep
import com.personal.algovisualizer.core.model.AlgorithmInfo
import com.personal.algovisualizer.core.model.PlaybackState
import com.personal.algovisualizer.core.model.VisualizerControlEvent
import com.personal.algovisualizer.core.model.VisualizerState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class SortingAlgorithmType(val info: AlgorithmInfo) {
    BUBBLE_SORT(BubbleSortInfo),
    INSERTION_SORT(InsertionSortInfo)
}

data class SortingUiState(
    val selectedAlgorithm: SortingAlgorithmType = SortingAlgorithmType.BUBBLE_SORT,
    val visualizerState: VisualizerState = VisualizerState(),
    val currentStep: SortingStep? = null
)

class SortingViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SortingUiState())
    val uiState: StateFlow<SortingUiState> = _uiState.asStateFlow()

    private var currentInputArray: List<Int> = emptyList()
    private var steps: List<SortingStep> = emptyList()
    private var currentStepIndex = 0
    private var playbackJob: Job? = null
    private var currentSpeedMs = 300L

    init {
        generateNewInput()
    }

    fun selectAlgorithm(type: SortingAlgorithmType) {
        if (_uiState.value.selectedAlgorithm == type) return
        playbackJob?.cancel()
        _uiState.update { it.copy(selectedAlgorithm = type) }
        recalculateSteps()
    }

    fun onEvent(event: VisualizerControlEvent) {
        when (event) {
            VisualizerControlEvent.Play -> play()
            VisualizerControlEvent.Pause -> pause()
            VisualizerControlEvent.StepForward -> stepForward()
            VisualizerControlEvent.StepBackward -> stepBackward()
            VisualizerControlEvent.Reset -> reset()
            VisualizerControlEvent.RandomizeInput -> randomizeInput()
            is VisualizerControlEvent.ChangeSpeed -> changeSpeed(event.speedMs)
        }
    }

    private fun generateNewInput() {
        playbackJob?.cancel()
        currentInputArray = List(10) { Random.nextInt(15, 95) }
        recalculateSteps()
    }

    private fun recalculateSteps() {
        playbackJob?.cancel()
        val algorithmType = _uiState.value.selectedAlgorithm
        steps = when (algorithmType) {
            SortingAlgorithmType.BUBBLE_SORT -> BubbleSort.generateSteps(currentInputArray)
            SortingAlgorithmType.INSERTION_SORT -> InsertionSort.generateSteps(currentInputArray)
        }
        currentStepIndex = 0
        updateUiState(PlaybackState.IDLE)
    }

    private fun play() {
        if (currentStepIndex >= steps.lastIndex) {
            currentStepIndex = 0
        }

        playbackJob?.cancel()
        _uiState.update {
            it.copy(
                visualizerState = it.visualizerState.copy(playbackState = PlaybackState.RUNNING)
            )
        }

        playbackJob = viewModelScope.launch {
            while (isActive && currentStepIndex < steps.lastIndex) {
                delay(currentSpeedMs)
                currentStepIndex++
                updateUiState(PlaybackState.RUNNING)
            }

            if (currentStepIndex >= steps.lastIndex) {
                updateUiState(PlaybackState.COMPLETED)
            }
        }
    }

    private fun pause() {
        playbackJob?.cancel()
        updateUiState(PlaybackState.PAUSED)
    }

    private fun stepForward() {
        if (currentStepIndex < steps.lastIndex) {
            currentStepIndex++
            updateUiState(PlaybackState.PAUSED)
        }
    }

    private fun stepBackward() {
        if (currentStepIndex > 0) {
            currentStepIndex--
            updateUiState(PlaybackState.PAUSED)
        }
    }

    private fun reset() {
        playbackJob?.cancel()
        currentStepIndex = 0
        updateUiState(PlaybackState.IDLE)
    }

    private fun randomizeInput() {
        generateNewInput()
    }

    private fun changeSpeed(speedMs: Long) {
        currentSpeedMs = speedMs
        _uiState.update {
            it.copy(
                visualizerState = it.visualizerState.copy(speedMs = speedMs)
            )
        }
        if (_uiState.value.visualizerState.playbackState == PlaybackState.RUNNING) {
            play()
        }
    }

    private fun updateUiState(playbackState: PlaybackState) {
        if (steps.isEmpty()) return
        val step = steps[currentStepIndex.coerceIn(0, steps.lastIndex)]
        _uiState.update {
            it.copy(
                visualizerState = VisualizerState(
                    playbackState = playbackState,
                    currentStep = currentStepIndex + 1,
                    totalSteps = steps.size,
                    speedMs = currentSpeedMs,
                    statusMessage = step.description
                ),
                currentStep = step
            )
        }
    }
}
