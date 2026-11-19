package com.example.noughts_and_crosses

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linearLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    var turn = "x"

    fun showGameDialogue(text: String) {
        AlertDialog.Builder(this)
            .setTitle(text)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    @Suppress("unused") // Called via cell click in `styles.xml`
    fun updateCell(view: View) {
        val cell = view as Button
        if (cell.text != getString(R.string.blank)) {
            showGameDialogue("Cell already filled!")
            return
        }

        if (turn == "x") {
            cell.setText(R.string.x)
            switchTurn()
        } else {
            cell.setText(R.string.o)
            switchTurn()
        }
    }

    fun switchTurn() {
        val turnValue = findViewById<TextView>(R.id.turnValue)

        if (turn == "x") {
            turn = "o"
            turnValue.text = getString(R.string.o)
        } else {
            turn = "x"
            turnValue.text = getString(R.string.x)
        }
    }
}