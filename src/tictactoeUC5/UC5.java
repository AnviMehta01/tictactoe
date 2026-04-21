package tictactoeUC5;

public class UC5 {

	    // Method to validate move
	    public static boolean isValidMove(char[][] board, int row, int col) {

	        // Check bounds
	        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
	            return false;
	        }

	        // Check if cell is empty
	        if (board[row][col] != ' ') {
	            return false;
	        }

	        return true;
	    }

	    public static void main(String[] args) {

	        char[][] board = {
	            {'X', 'O', ' '},
	            {' ', 'X', ' '},
	            {'O', ' ', ' '}
	        };

	        int row = 1;
	        int col = 2;

	        if (isValidMove(board, row, col)) {
	            System.out.println("Valid Move");
	        } else {
	            System.out.println("Invalid Move");
	        }
	    }
	}
