package titactoeapp;

import java.util.Random;

public class uc2 {
	static char currentPlayer;
    static char player1Symbol;
    static char player2Symbol;

    public static void toss() {
        Random rand = new Random();
        int tossResult = rand.nextInt(2); // 0 or 1

        if (tossResult == 0) {
            currentPlayer = 'X';
            player1Symbol = 'X';
            player2Symbol = 'O';
            System.out.println("Player 1 won the toss and will play first as X");
        } else {
            currentPlayer = 'O';
            player1Symbol = 'O';
            player2Symbol = 'X';
            System.out.println("Player 2 won the toss and will play first as O");
        }
    }

    public static void main(String[] args) {
        System.out.println("Starting Tic-Tac-Toe...");
        toss();

        System.out.println("Current Player: " + currentPlayer);
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }

}
