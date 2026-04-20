package titactoeapp;

public class uc5 {
	 public static boolean isValidMove(char[][] board, int row, int col) {

	        // Check bounds (0–2)
	        if (row < 0 || row > 2 || col < 0 || col > 2) {
	            System.out.println("Invalid move! Row and column must be between 0 and 2.");
	            return false;
	        }
      if (board[row][col] != '-') {
	            System.out.println("Cell already occupied! Choose another.");
	            return false;
	        }

	        return true;
	    }

	    public static void main(String[] args) {

	        char[][] board = {
	                {'-', '-', '-'},
	                {'-', '-', '-'},
	                {'-', '-', '-'}
	        };

	        int row = 1;
	        int col = 1;

	        if (isValidMove(board, row, col)) {
	            System.out.println("Move is valid!");
	        } else {
	            System.out.println("Move is invalid!");
	        }
	    }

}
