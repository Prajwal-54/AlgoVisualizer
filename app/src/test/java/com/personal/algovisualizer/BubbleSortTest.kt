package com.personal.algovisualizer

import com.personal.algovisualizer.core.algorithm.sorting.BubbleSort
import com.personal.algovisualizer.core.algorithm.sorting.ElementState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BubbleSortTest {

    @Test
    fun bubbleSort_sortsUnsortedArray() {
        val input = listOf(5, 2, 8, 1, 9)
        val steps = BubbleSort.generateSteps(input)

        assertTrue("Steps should not be empty", steps.isNotEmpty())

        val lastStep = steps.last()
        val resultValues = lastStep.array.map { it.value }
        assertEquals(listOf(1, 2, 5, 8, 9), resultValues)

        val allSorted = lastStep.array.all { it.state == ElementState.SORTED }
        assertTrue("All elements in final step should be marked SORTED", allSorted)
    }

    @Test
    fun bubbleSort_alreadySortedArray() {
        val input = listOf(1, 2, 3, 4, 5)
        val steps = BubbleSort.generateSteps(input)

        val lastStep = steps.last()
        val resultValues = lastStep.array.map { it.value }
        assertEquals(listOf(1, 2, 3, 4, 5), resultValues)
    }
}
