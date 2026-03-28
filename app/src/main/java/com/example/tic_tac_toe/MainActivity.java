package com.example.tic_tac_toe;


import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button[][] buttons = new Button[3][3];
    int[][] board = new int[3][3];

    int currentPlayer = 1; // 1 = X, 2 = O

    TextView status;
    Button resetBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        status = findViewById(R.id.status);
        resetBtn = findViewById(R.id.resetBtn);

        // Initialize buttons
        buttons[0][0] = findViewById(R.id.btn00);
        buttons[0][1] = findViewById(R.id.btn01);
        buttons[0][2] = findViewById(R.id.btn02);

        buttons[1][0] = findViewById(R.id.btn10);
        buttons[1][1] = findViewById(R.id.btn11);
        buttons[1][2] = findViewById(R.id.btn12);

        buttons[2][0] = findViewById(R.id.btn20);
        buttons[2][1] = findViewById(R.id.btn21);
        buttons[2][2] = findViewById(R.id.btn22);

        // Add click listeners
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                int finalI = i;
                int finalJ = j;

                buttons[i][j].setOnClickListener(v -> handleClick(finalI, finalJ));
            }
        }

        // Reset
        resetBtn.setOnClickListener(v -> resetGame());
    }

    private void handleClick(int i, int j) {

        if (board[i][j] != 0) return;

        if (currentPlayer == 1) {
            buttons[i][j].setText(getString(R.string.x));
            board[i][j] = 1;
        } else {
            buttons[i][j].setText(getString(R.string.o));
            board[i][j] = 2;
        }

        if (checkWinner()) {

            if (currentPlayer == 1)
                status.setText(getString(R.string.player_x_wins));
            else
                status.setText(getString(R.string.player_o_wins));

            Toast.makeText(this, getString(R.string.game_over), Toast.LENGTH_SHORT).show();
            disableButtons();

        } else if (isDraw()) {

            status.setText(getString(R.string.draw));

        } else {

            currentPlayer = (currentPlayer == 1) ? 2 : 1;

            if (currentPlayer == 1)
                status.setText(getString(R.string.player_x_turn));
            else
                status.setText(getString(R.string.player_o_turn));
        }
    }

    private boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2] &&
                    board[i][0] != 0)
                return true;

            if (board[0][i] == board[1][i] &&
                    board[1][i] == board[2][i] &&
                    board[0][i] != 0)
                return true;
        }

        if (board[0][0] == board[1][1] &&
                board[1][1] == board[2][2] &&
                board[0][0] != 0)
            return true;

        if (board[0][2] == board[1][1] &&
                board[1][1] == board[2][0] &&
                board[0][2] != 0)
            return true;

        return false;
    }

    private boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0)
                    return false;
            }
        }

        return true;
    }

    private void resetGame() {

        currentPlayer = 1;
        status.setText(getString(R.string.player_x_turn));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                board[i][j] = 0;
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
            }
        }
    }

    private void disableButtons() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }
}