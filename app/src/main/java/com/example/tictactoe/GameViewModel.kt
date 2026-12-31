package com.example.tictactoe

import androidx.lifecycle.ViewModel

class GameViewModel : ViewModel() {

    var board: Array<Array<String>> = Array(3) { Array(3) { "" } }
    var currentPlayer: String = "X"
    var gameOver: Boolean = false
    var winnerText: String? = null
    var winningLine: List<Pair<Int, Int>> = emptyList()

    fun makeMove(row: Int, col: Int): Boolean {
        if (gameOver || board[row][col].isNotEmpty()) {
            return false
        }

        board[row][col] = currentPlayer

        val winLine = findWinningLine(currentPlayer)
        if (winLine != null) {
            winningLine = winLine
            winnerText = "Победил: $currentPlayer"
            gameOver = true
        } else if (isBoardFull()) {
            winnerText = "Ничья!"
            gameOver = true
        } else {
            currentPlayer = if (currentPlayer == "X") "O" else "X"
        }

        return true
    }

    private fun findWinningLine(player: String): List<Pair<Int, Int>>? {
        for (i in 0..2) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return listOf(Pair(i, 0), Pair(i, 1), Pair(i, 2))
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return listOf(Pair(0, i), Pair(1, i), Pair(2, i))
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return listOf(Pair(0, 0), Pair(1, 1), Pair(2, 2))
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return listOf(Pair(0, 2), Pair(1, 1), Pair(2, 0))
        }
        return null
    }

    private fun isBoardFull(): Boolean {
        for (r in 0..2) {
            for (c in 0..2) {
                if (board[r][c].isEmpty()) return false
            }
        }
        return true
    }

    fun resetGame() {
        board = Array(3) { Array(3) { "" } }
        currentPlayer = "X"
        gameOver = false
        winnerText = null
        winningLine = emptyList()
    }
}