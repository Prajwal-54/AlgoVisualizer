package com.personal.algovisualizer.core.model

enum class AlgorithmCategory(val displayName: String, val description: String) {
    SORTING("Sorting", "Visualize how elements in array are ordered step-by-step"),
    SEARCHING("Searching", "Visualize search techniques like Binary Search or Linear Search"),
    PATHFINDING("Pathfinding & Graph", "Visualize graph traversal like BFS, DFS, Dijkstra, or A*"),
    DYNAMIC_PROGRAMMING("Dynamic Programming", "Visualize subproblem memoization and tabular DP Solutions"),
    TREE("Trees & Data Structures", "Visualize binary tree traversals, heaps, and balanced trees")
}

data class AlgorithmInfo(
    val id: String,
    val name: String,
    val category: AlgorithmCategory,
    val description: String,
    val timeComplexityBest: String,
    val timeComplexityAverage: String,
    val timeComplexityWorst: String,
    val spaceComplexity: String
)

enum class PlaybackState {
    IDLE,
    RUNNING,
    PAUSED,
    COMPLETED
}

data class VisualizerState(
    val playbackState: PlaybackState = PlaybackState.IDLE,
    val currentStep: Int = 0,
    val totalSteps: Int = 0,
    val speedMs: Long = 300L,
    val statusMessage: String = "Ready to start visualization"
)

sealed interface VisualizerControlEvent {
    data object Play : VisualizerControlEvent
    data object Pause : VisualizerControlEvent
    data object StepForward : VisualizerControlEvent
    data object StepBackward : VisualizerControlEvent
    data object Reset : VisualizerControlEvent
    data object RandomizeInput : VisualizerControlEvent
    data class ChangeSpeed(val speedMs: Long) : VisualizerControlEvent
}
