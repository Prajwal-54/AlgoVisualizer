package com.personal.algovisualizer.core.algorithm.sorting

enum class ElementState {
    DEFAULT,
    COMPARING,
    SWAPPING,
    SORTED
}

data class SortingElement(
    val value: Int,
    val state: ElementState = ElementState.DEFAULT
)

data class SortingStep(
    val array: List<SortingElement>,
    val description: String,
    val comparisonsCount: Int = 0,
    val swapsCount: Int = 0,
    val activePass: Int = 1
)
