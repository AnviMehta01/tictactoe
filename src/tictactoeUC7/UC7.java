package tictactoeUC7;

import java.util.Random;

public class UC7 {

	    static Random rand = new Random();

	    // Method to generate random valid move
	    public static int[] getRandomMove(char[][] board) {

	        int row, col;

	        while (true) {
	            int slot = rand.nextInt(9) + 1;  // 1 to 9

	            // Convert slot to row & column (UC4 logic)
	            slot = slot - 1;
	            row = slot / 3;
	            col = slot % 3;

	            // Validate move (UC5 logic)
	            if (board[row][col] == ' ') {
	                return new int[]{row, col};
	            }
	        }
	    }

	    public static void main(String[] args) {

	        char[][] board = {
	            {'X', 'O', 'X'},
	            {' ', 'O', ' '},
	            {' ', ' ', 'X'}
	        };

	        int[] move = getRandomMove(board);

	        System.out.println("Computer chose:");
	        System.out.println("Row: " + move[0]);
	        System.out.println("Column: " + move[1]);
	    }
	}
