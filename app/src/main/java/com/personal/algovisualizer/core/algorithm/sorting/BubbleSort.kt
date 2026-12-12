package com.personal.algovisualizer.core.algorithm.sorting

import com.personal.algovisualizer.core.model.AlgorithmCategory
import com.personal.algovisualizer.core.model.AlgorithmInfo

val BubbleSortInfo = AlgorithmInfo(
    id = "bubble_sort",
    name = "Bubble Sort",
    category = AlgorithmCategory.SORTING,
    description = "Repeatedly steps through the list, compares adjacent elements, and swaps them if they are in the wrong order.",
    timeComplexityBest = "O(N)",
    timeComplexityAverage = "O(N²)",
    timeComplexityWorst = "O(N²)",
    spaceComplexity = "O(1)"
)

object BubbleSort {

    fun generateSteps(initialList: List<Int>): List<SortingStep> {
        val steps = mutableListOf<SortingStep>()
        val arr = initialList.toMutableList()
        val n = arr.size
        var comparisons = 0
        var swaps = 0
        val sortedIndices = mutableSetOf<Int>()

        // Initial step
        steps.add(
            SortingStep(
                array = arr.mapIndexed { idx, v ->
                    SortingElement(v, if (sortedIndices.contains(idx)) ElementState.SORTED else ElementState.DEFAULT)
                },
                description = "Initial unsorted array generated.",
                comparisonsCount = comparisons,
                swapsCount = swaps,
                activePass = 1
            )
        )

        for (i in 0 until n - 1) {
            var swappedInPass = false
            for (j in 0 until n - 1 - i) {
                comparisons++

                // Step 1: Compare
                steps.add(
                    SortingStep(
                        array = arr.mapIndexed { idx, v ->
                            val state = when {
                                sortedIndices.contains(idx) -> ElementState.SORTED
                                idx == j || idx == j + 1 -> ElementState.COMPARING
                                else -> ElementState.DEFAULT
                            }
                            SortingElement(v, state)
                        },
                        description = "Comparing arr[$j] (${arr[j]}) and arr[${j + 1}] (${arr[j + 1]}).",
                        comparisonsCount = comparisons,
                        swapsCount = swaps,
                        activePass = i + 1
                    )
                )

                if (arr[j] > arr[j + 1]) {
                    val temp = arr[j]
                    arr[j] = arr[j + 1]
                    arr[j + 1] = temp
                    swaps++
                    swappedInPass = true

                    // Step 2: Swap
                    steps.add(
                        SortingStep(
                            array = arr.mapIndexed { idx, v ->
                                val state = when {
                                    sortedIndices.contains(idx) -> ElementState.SORTED
                                    idx == j || idx == j + 1 -> ElementState.SWAPPING
                                    else -> ElementState.DEFAULT
                                }
                                SortingElement(v, state)
                            },
                            description = "Swapped ${arr[j + 1]} and ${arr[j]} (${arr[j + 1]} > ${arr[j]}).",
                            comparisonsCount = comparisons,
                            swapsCount = swaps,
                            activePass = i + 1
                        )
                    )
                }
            }

            // Mark position (n - 1 - i) as sorted
            sortedIndices.add(n - 1 - i)

            steps.add(
                SortingStep(
                    array = arr.mapIndexed { idx, v ->
                        SortingElement(v, if (sortedIndices.contains(idx)) ElementState.SORTED else ElementState.DEFAULT)
                    },
                    description = "Pass ${i + 1} complete. Element ${arr[n - 1 - i]} is in its sorted position.",
                    comparisonsCount = comparisons,
                    swapsCount = swaps,
                    activePass = i + 1
                )
            )

            if (!swappedInPass) {
                for (k in 0 until n - 1 - i) {
                    sortedIndices.add(k)
                }
                break
            }
        }

        for (k in 0 until n) {
            sortedIndices.add(k)
        }
        steps.add(
            SortingStep(
                array = arr.map { SortingElement(it, ElementState.SORTED) },
                description = "Bubble Sort complete! Entire array is sorted in $comparisons comparisons and $swaps swaps.",
                comparisonsCount = comparisons,
                swapsCount = swaps,
                activePass = n - 1
            )
        )

        return steps
    }
}
