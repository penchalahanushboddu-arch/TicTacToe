package org.example;

public class Main {
    static char[][] board = new char[3][3];

    static void main(String[] args) {

        // Initialize board
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = '-';
            }
        }

        placeMove(1, 1, 'X');
        System.out.println(board[1][1]);
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}
