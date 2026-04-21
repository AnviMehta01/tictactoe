package tictactoeUC4;

public class UC4 {

	    // Method to convert slot to row & column
	    public static int[] convertSlotToIndex(int slot) {

	        slot = slot - 1; // convert to 0-based index

	        int row = slot / 3;
	        int col = slot % 3;

	        return new int[]{row, col};
	    }

	    public static void main(String[] args) {

	        int slot = 5; // example input

	        int[] result = convertSlotToIndex(slot);

	        System.out.println("Row: " + result[0]);
	        System.out.println("Column: " + result[1]);
	    }
	}
