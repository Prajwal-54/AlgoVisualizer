package com.personal.algovisualizer.core.algorithm.sorting

import com.personal.algovisualizer.core.model.AlgorithmCategory
import com.personal.algovisualizer.core.model.AlgorithmInfo

val InsertionSortInfo = AlgorithmInfo(
    id = "insertion_sort",
    name = "Insertion Sort",
    category = AlgorithmCategory.SORTING,
    description = "Builds the final sorted array one item at a time by inserting each element into its correct position.",
    timeComplexityBest = "O(N)",
    timeComplexityAverage = "O(N²)",
    timeComplexityWorst = "O(N²)",
    spaceComplexity = "O(1)"
)

object InsertionSort {

    fun generateSteps(initialList: List<Int>): List<SortingStep> {
        val steps = mutableListOf<SortingStep>()
        val arr = initialList.toMutableList()
        val n = arr.size
        var comparisons = 0
        var swaps = 0
        val sortedIndices = mutableSetOf<Int>()

        sortedIndices.add(0)

        // Initial step
        steps.add(
            SortingStep(
                array = arr.mapIndexed { idx, v ->
                    SortingElement(v, if (sortedIndices.contains(idx)) ElementState.SORTED else ElementState.DEFAULT)
                },
                description = "Initial array. Element at index 0 (${arr[0]}) is considered sorted.",
                comparisonsCount = comparisons,
                swapsCount = swaps,
                activePass = 1
            )
        )

        for (i in 1 until n) {
            var j = i

            // Step 1: Highlight key element being inserted
            steps.add(
                SortingStep(
                    array = arr.mapIndexed { idx, v ->
                        val state = when {
                            idx == i -> ElementState.SWAPPING
                            sortedIndices.contains(idx) -> ElementState.SORTED
                            else -> ElementState.DEFAULT
                        }
                        SortingElement(v, state)
                    },
                    description = "Inserting arr[$i] (${arr[i]}) into the sorted sub-array.",
                    comparisonsCount = comparisons,
                    swapsCount = swaps,
                    activePass = i
                )
            )

            while (j > 0) {
                comparisons++

                // Step 2: Compare key with preceding element
                steps.add(
                    SortingStep(
                        array = arr.mapIndexed { idx, v ->
                            val state = when {
                                idx == j || idx == j - 1 -> ElementState.COMPARING
                                sortedIndices.contains(idx) -> ElementState.SORTED
                                else -> ElementState.DEFAULT
                            }
                            SortingElement(v, state)
                        },
                        description = "Comparing arr[$j] (${arr[j]}) with sorted element arr[${j - 1}] (${arr[j - 1]}).",
                        comparisonsCount = comparisons,
                        swapsCount = swaps,
                        activePass = i
                    )
                )

                if (arr[j] < arr[j - 1]) {
                    val temp = arr[j]
                    arr[j] = arr[j - 1]
                    arr[j - 1] = temp
                    swaps++

                    // Step 3: Shift/Swap
                    steps.add(
                        SortingStep(
                            array = arr.mapIndexed { idx, v ->
                                val state = when {
                                    idx == j || idx == j - 1 -> ElementState.SWAPPING
                                    sortedIndices.contains(idx) -> ElementState.SORTED
                                    else -> ElementState.DEFAULT
                                }
                                SortingElement(v, state)
                            },
                            description = "Shifted ${arr[j]} left. Swapped with ${arr[j - 1]}.",
                            comparisonsCount = comparisons,
                            swapsCount = swaps,
                            activePass = i
                        )
                    )
                    j--
                } else {
                    break
                }
            }

            for (k in 0..i) {
                sortedIndices.add(k)
            }

            steps.add(
                SortingStep(
                    array = arr.mapIndexed { idx, v ->
                        SortingElement(v, if (sortedIndices.contains(idx)) ElementState.SORTED else ElementState.DEFAULT)
                    },
                    description = "Sub-array 0..$i is now sorted.",
                    comparisonsCount = comparisons,
                    swapsCount = swaps,
                    activePass = i
                )
            )
        }

        for (k in 0 until n) {
            sortedIndices.add(k)
        }

        steps.add(
            SortingStep(
                array = arr.map { SortingElement(it, ElementState.SORTED) },
                description = "Insertion Sort complete! Entire array is sorted in $comparisons comparisons and $swaps shifts.",
                comparisonsCount = comparisons,
                swapsCount = swaps,
                activePass = n - 1
            )
        )

        return steps
    }
}
