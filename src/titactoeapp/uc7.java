package titactoeapp;
import java.util.Random;
public class uc7 {
	   static char[][] board = new char[3][3];

	    public static void main(String[] args) {

	        
	        placeMove(0, 0, 'X');

	        
	        computerMove();

	       
	        printBoard();
	    }

	   
	    static void placeMove(int row, int col, char symbol) {
	        board[row][col] = symbol;
	    }

	   
	    static void computerMove() {
	        Random rand = new Random();
	        int slot;

	        while (true) {
	            slot = rand.nextInt(9) + 1; // 1–9

	            int row = (slot - 1) / 3;
	            int col = (slot - 1) % 3;

	            if (board[row][col] == '\0') { // empty check
	                placeMove(row, col, 'O');
	                System.out.println("Computer placed at slot: " + slot);
	                break;
	            }
	        }
	    }
static void printBoard() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                char value = (board[i][j] == '\0') ? '-' : board[i][j];
	                System.out.print(value + " ");
	            }
	            System.out.println();
	        }
	    }
	}

