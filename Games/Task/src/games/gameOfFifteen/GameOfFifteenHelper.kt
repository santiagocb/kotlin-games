package games.gameOfFifteen

/*
 * This function should return the parity of the permutation.
 * true - the permutation is even
 * false - the permutation is odd
 * https://en.wikipedia.org/wiki/Parity_of_a_permutation

 * If the game of fifteen is started with the wrong parity, you can't get the correct result
 *   (numbers sorted in the right order, empty cell at last).
 * Thus the initial permutation should be correct.
 */
fun isEven(permutation: List<Int>): Boolean {
    // Step 1: Initialize the inversion count
    var inversionCount = 0

    // Step 2: Count the number of inversions in the permutation
    for (i in permutation.indices) {
        for (j in i + 1 until permutation.size) {
            if (permutation[i] > permutation[j]) {
                inversionCount++
            }
        }
    }

    // Step 3: Determine if the inversion count is even or odd
    return inversionCount % 2 == 0
}