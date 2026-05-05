package org.example;

public class Main {
    static boolean isHumanTurn = true;
    static boolean gameOver = false;
    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's turn");
                // simulate human move
            } else {
                System.out.println("Computer's turn");
                // simulate computer move
            }
            gameOver = checkGameOver();
            isHumanTurn = !isHumanTurn;
        }

        System.out.println("Game Over!");
    }

    static boolean checkGameOver() {
        return true; // Replace with real logic later
    }
}
