package tictactoeUC2;

import java.util.Random;

public class UC2 {

    public static void main(String[] args) {

        // Step 1: Create random object
        Random rand = new Random();

        // Step 2: Generate random number (0 or 1)
        int toss = rand.nextInt(2);

        char player1Symbol, player2Symbol;
        int currentPlayer;

        // Step 3: Decide who starts
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
            System.out.println("Player 1 starts!");
        } else {
            currentPlayer = 2;
            player2Symbol = 'X';
            player1Symbol = 'O';
            System.out.println("Player 2 starts!");
        }

        // Step 4: Display symbols
        System.out.println("Player 1 symbol: " + player1Symbol);
        System.out.println("Player 2 symbol: " + player2Symbol);
    }
}