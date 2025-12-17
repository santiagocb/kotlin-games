package games.gameOfFifteen

interface GameOfFifteenInitializer {
    /*
     * Even permutation of numbers 1..15
     * used to initialized the first 15 cells on a board.
     * The last cell is empty.
     */
    val initialPermutation: List<Int>
}

class RandomGameInitializer : GameOfFifteenInitializer {
    /*
     * Generate a random permutation from 1 to 15.
     * `shuffled()` function might be helpful.
     * If the permutation is not even, make it even (for instance,
     * by swapping two numbers).
     */
    override val initialPermutation by lazy {
        var permutation = (1..15).shuffled()

        // If the permutation is odd, swap two elements to make it even
        if (!isEven(permutation)) {
            permutation = permutation.toMutableList().apply {
                val temp = this[0] // Swap the first two elements
                this[0] = this[1]
                this[1] = temp
            }
        }

        permutation
    }
}

