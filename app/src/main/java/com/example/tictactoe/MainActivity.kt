package com.example.tictactoe

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.tictactoe.databinding.ActivityMainBinding
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: GameViewModel by viewModels()
    private lateinit var buttons: Array<Array<MaterialButton>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        buttons = arrayOf(
            arrayOf(binding.btn00, binding.btn01, binding.btn02),
            arrayOf(binding.btn10, binding.btn11, binding.btn12),
            arrayOf(binding.btn20, binding.btn21, binding.btn22)
        )

        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].setOnClickListener {
                    if (viewModel.makeMove(r, c)) {
                        updateUI()
                    }
                }
            }
        }

        binding.btnRestart.setOnClickListener {
            viewModel.resetGame()
            updateUI()
        }

        binding.btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        updateUI()
    }

    private fun updateUI() {
        binding.tvStatus.text = viewModel.winnerText ?: "Ход: ${viewModel.currentPlayer}"

        val defaultColor = ColorStateList.valueOf(Color.parseColor("#6750A4"))
        val winColor = ColorStateList.valueOf(Color.parseColor("#2E7D32"))

        for (r in 0..2) {
            for (c in 0..2) {
                val cellText = viewModel.board[r][c]
                val btn = buttons[r][c]

                btn.text = cellText
                btn.isEnabled = cellText.isEmpty() && !viewModel.gameOver

                val isWinningCell = viewModel.winningLine.contains(Pair(r, c))
                btn.backgroundTintList = if (isWinningCell) winColor else defaultColor
            }
        }
    }
}