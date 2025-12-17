package games.game2048

import board.Cell
import board.Direction
import board.GameBoard
import board.createGameBoard
import games.game.Game

/*
 * Your task is to implement the game 2048 https://en.wikipedia.org/wiki/2048_(video_game).
 * Implement the utility methods below.
 *
 * After implementing it you can try to play the game running 'PlayGame2048'.
 */
fun newGame2048(initializer: Game2048Initializer<Int> = RandomGame2048Initializer): Game =
        Game2048(initializer)

class Game2048(private val initializer: Game2048Initializer<Int>) : Game {
    private val board = createGameBoard<Int?>(4)

    override fun initialize() {
        repeat(2) {
            board.addNewValue(initializer)
        }
    }

    override fun canMove() = board.any { it == null }

    override fun hasWon() = board.any { it == 2048 }

    override fun processMove(direction: Direction) {
        if (board.moveValues(direction)) {
            board.addNewValue(initializer)
        }
    }

    override fun get(i: Int, j: Int): Int? = board.run { get(getCell(i, j)) }
}

/*
 * Add a new value produced by 'initializer' to a specified cell in a board.
 */
fun GameBoard<Int?>.addNewValue(initializer: Game2048Initializer<Int>) {
    val pair = initializer.nextValue(this)
    if (pair != null) {
        this.set(pair.first, pair.second)
    }
}

/*
 * Update the values stored in a board,
 * so that the values were "moved" in a specified rowOrColumn only.
 * Use the helper function 'moveAndMergeEqual' (in Game2048Helper.kt).
 * The values should be moved to the beginning of the row (or column),
 * in the same manner as in the function 'moveAndMergeEqual'.
 * Return 'true' if the values were moved and 'false' otherwise.
 */
fun GameBoard<Int?>.moveValuesInRowOrColumn(rowOrColumn: List<Cell>): Boolean {
    // Step 1: Get the current values in the row or column
    val currentValues = rowOrColumn.map { this[it] }

    // Step 2: Apply moveAndMergeEqual to get the new values
    val newValues = currentValues.moveAndMergeEqual { it * 2 }

    // Step 3: Update the board with the new values and track changes
    var valuesChanged = false
    rowOrColumn.forEachIndexed { index, cell ->
        if (this[cell] != newValues.getOrNull(index)) {
            this[cell] = newValues.getOrNull(index)
            valuesChanged = true
        }
    }

    // Step 4: Return whether any values were changed
    return valuesChanged
}

/*
 * Update the values stored in a board,
 * so that the values were "moved" to the specified direction
 * following the rules of the 2048 game .
 * Use the 'moveValuesInRowOrColumn' function above.
 * Return 'true' if the values were moved and 'false' otherwise.
 */
fun GameBoard<Int?>.moveValues(direction: Direction): Boolean {
    // Step 1: Extract rows or columns based on the direction
    val rowsOrColumns = when (direction) {
        Direction.UP -> (1..width).map { getColumn(1..width, it) } // Each column for UP
        Direction.DOWN -> (1..width).map { getColumn(width downTo 1, it) } // Each reversed column for DOWN
        Direction.LEFT -> (1..width).map { getRow(it, 1..width) } // Each row for LEFT
        Direction.RIGHT -> (1..width).map { getRow(it, width downTo 1) } // Each reversed row for RIGHT
    }

    // Step 2: Process each row or column and track any changes
    return rowsOrColumns.fold(false) { changed, rowOrColumn ->
        moveValuesInRowOrColumn(rowOrColumn) || changed
    }
}