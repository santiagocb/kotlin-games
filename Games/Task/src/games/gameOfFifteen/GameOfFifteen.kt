package games.gameOfFifteen

import board.Direction
import board.GameBoard
import board.createGameBoard
import games.game.Game

/*
 * Implement the Game of Fifteen (https://en.wikipedia.org/wiki/15_puzzle).
 * When you finish, you can play the game by executing 'PlayGameOfFifteen'.
 */
fun newGameOfFifteen(initializer: GameOfFifteenInitializer = RandomGameInitializer()): Game =
    object : Game {
        private val board: GameBoard<Int?> = createGameBoard(4)

        override fun initialize() {
            val initialPermutation = initializer.initialPermutation
            val allCells = board.getAllCells().toList()

            // Fill the cells with initial permutation
            initialPermutation.forEachIndexed { index, value ->
                board[allCells[index]] = value
            }
            board[allCells.last()] = null // Set last cell as empty
        }

        override fun canMove(): Boolean {
            // Find the empty cell and check if there are any valid neighbors
            val emptyCell = board.find { it == null } ?: return false
            return Direction.values().any { direction ->
                with(board) {
                    emptyCell.getNeighbour(direction)
                } != null
            }
        }

        override fun processMove(direction: Direction) {

            val emptyCell = board.find { it == null } ?: return

            val neighbor = with(board) {
                emptyCell.getNeighbour(direction.reversed())
            } ?: return

            // Swap values between the empty cell and the neighbor
            board[emptyCell] = board[neighbor]
            board[neighbor] = null
        }

        override fun hasWon(): Boolean {
            // Check for winning state: matches [1, 2, ..., 15, null]
            val expectedState = (1..15).toList() + null
            val currentState = board.getAllCells().map { board[it] }
            return currentState == expectedState
        }

        override fun get(i: Int, j: Int): Int? {
            return board[board.getCell(i, j)]
        }
    }
