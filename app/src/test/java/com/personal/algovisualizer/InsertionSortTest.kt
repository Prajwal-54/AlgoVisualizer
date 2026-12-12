package com.personal.algovisualizer

import com.personal.algovisualizer.core.algorithm.sorting.ElementState
import com.personal.algovisualizer.core.algorithm.sorting.InsertionSort
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class InsertionSortTest {

    @Test
    fun insertionSort_sortsUnsortedArray() {
        val input = listOf(9, 4, 1, 7, 3)
        val steps = InsertionSort.generateSteps(input)

        assertTrue("Steps should not be empty", steps.isNotEmpty())

        val lastStep = steps.last()
        val resultValues = lastStep.array.map { it.value }
        assertEquals(listOf(1, 3, 4, 7, 9), resultValues)

        val allSorted = lastStep.array.all { it.state == ElementState.SORTED }
        assertTrue("All elements in final step should be marked SORTED", allSorted)
    }

    @Test
    fun insertionSort_alreadySortedArray() {
        val input = listOf(1, 2, 3, 4, 5)
        val steps = InsertionSort.generateSteps(input)

        val lastStep = steps.last()
        val resultValues = lastStep.array.map { it.value }
        assertEquals(listOf(1, 2, 3, 4, 5), resultValues)
    }
}
