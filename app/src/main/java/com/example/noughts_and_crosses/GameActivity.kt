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

class GameActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gameLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * Quits the game activity to return to home screen.
     *
     * @param view The button that is clicked.
     */
    @Suppress("unused") // Called via android:onClick in game layouts
    fun returnToHomeScreen(view: View) {
        finish()
    }

    // Array of winning cell combinations
    val winningCombinations = arrayOf(
        arrayOf(0, 1, 2),
        arrayOf(3, 4, 5),
        arrayOf(6, 7, 8),
        arrayOf(0, 3, 6),
        arrayOf(1, 4, 7),
        arrayOf(2, 5, 8),
        arrayOf(0, 4, 8),
        arrayOf(2, 4, 6)
    )

    // Array to translate combination indexes to real element IDs
    val indexToCell = arrayOf(
        R.id.cell0,
        R.id.cell1,
        R.id.cell2,
        R.id.cell3,
        R.id.cell4,
        R.id.cell5,
        R.id.cell6,
        R.id.cell7,
        R.id.cell8
    )

    var turn = "x"

    /**
     * Shows a dialogue box to the user.
     *
     * @param text The text to show to the user.
     * @param function _(Optional)_ A function to execute when dismissing the dialogue.
     */
    fun showGameDialogue(text: String, function: (() -> Unit)? = null) {
        val dialog = AlertDialog.Builder(this)
            .setTitle(text)
            .setPositiveButton("OK") { dialogInterface, _ ->
                function?.invoke()
                dialogInterface.dismiss()
            }
            .create()

        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.show()
    }

    /**
     * Updates a cell with an X or O.
     * Called when a cell is clicked in the UI.
     * Additionally checks for win/draw once cell updated.
     *
     * @param view The cell (button) being clicked.
     */
    @Suppress("unused") // Called via cell click in `styles.xml`
    fun updateCell(view: View) {
        val cell = view as Button
        val cellId = resources.getResourceEntryName(cell.id)
        val cellIndex = cellId.replace("cell", "").toInt()

        if (cell.text != getString(R.string.blank)) {
            showGameDialogue("Cell already filled!")
            return
        }

        if (turn == "x") {
            cell.setText(R.string.x)
            val win = checkWin(cellIndex)
            if (!win) {
                switchTurn()
            }
        } else {
            cell.setText(R.string.o)
            val win = checkWin(cellIndex)
            if (!win) {
                switchTurn()
            }
        }
        if (checkDraw()) {
            showGameDialogue("It's a draw!", ::resetBoard)
        }
    }

    /**
     * Switches the turn and updates the UI.
     *
     */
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

    /**
     * Checks for a win on the board based on a given cell index.
     *
     * @param index The index of the most recently placed cell.
     * @return true if winning move, else false.
     */
    fun checkWin(index: Int): Boolean {
        for (combination in winningCombinations) {
            if (combination.contains(index)) {
                val cell1 = findViewById<Button>(indexToCell[combination[0]])
                val cell2 = findViewById<Button>(indexToCell[combination[1]])
                val cell3 = findViewById<Button>(indexToCell[combination[2]])

                val uniqueValues = setOf(cell1.text, cell2.text, cell3.text)

                if (uniqueValues.size == 1 && uniqueValues.first() != getString(R.string.blank)) {
                    showGameDialogue("Player ${uniqueValues.first()} wins!", ::resetBoard)
                    return true
                }
            }
        }
        return false
    }

    /**
     * Checks for a draw on the board (all cells filled).
     *
     * @return true if draw, otherwise false.
     */
    fun checkDraw(): Boolean {
        for (i in 0..8) {
            val cell = findViewById<Button>(indexToCell[i])
            if (cell.text == getString(R.string.blank)) {
                return false
            }
        }
        return true
    }

    /**
     * Resets the board.
     * - Clears the grid.
     * - Resets turn back to X.
     *
     */
    fun resetBoard() {
        for (i in 0..indexToCell.size - 1) {
            val cell = findViewById<Button>(indexToCell[i])
            cell.setText(R.string.blank)
        }
        turn = "x"
        val turnValue = findViewById<TextView>(R.id.turnValue)
        turnValue.text = getString(R.string.x)
    }
}
