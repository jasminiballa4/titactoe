package titactoeapp;
import java.util.Random;
import java.util.Scanner;

public class uc8 {
	    static char[][] board = new char[3][3];
	    static char currentPlayer = 'X'; 

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            printBoard();

	            if (currentPlayer == 'X') {
	              
	                System.out.print("Enter slot (1-9): ");
	                int slot = sc.nextInt();

	                int row = (slot - 1) / 3;
	                int col = (slot - 1) % 3;

	                if (board[row][col] == '\0') {
	                    placeMove(row, col, 'X');
	                    currentPlayer = 'O'; // switch turn
	                } else {
	                    System.out.println("Cell already filled. Try again.");
	                    continue;
	                }

	            } else {

	                computerMove();
	                currentPlayer = 'X'; // switch turn
	            }

	        
	            if (checkWin('X')) {
	                printBoard();
	                System.out.println("Player X Wins!");
	                break;
	            }

	            if (checkWin('O')) {
	                printBoard();
	                System.out.println("Computer Wins!");
	                break;
	            }

	          
	            if (isBoardFull()) {
	                printBoard();
	                System.out.println("It's a Draw!");
	                break;
	            }
	        }

	        sc.close();
	    }

	    
	    static void placeMove(int row, int col, char symbol) {
	        board[row][col] = symbol;
	    }

	    static void computerMove() {
	        Random rand = new Random();
	        int slot;

	        while (true) {
	            slot = rand.nextInt(9) + 1;

	            int row = (slot - 1) / 3;
	            int col = (slot - 1) % 3;

	            if (board[row][col] == '\0') {
	                placeMove(row, col, 'O');
	                System.out.println("Computer chose: " + slot);
	                break;
	            }
	        }
	    }

	    

	    static boolean isBoardFull() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (board[i][j] == '\0') {
	                    return false;
	                }
	            }
	        }
	        return true;
	    }

	    static boolean checkWin(char symbol) {

	       
	        for (int i = 0; i < 3; i++) {
	            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
	                return true;

	            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
	                return true;
	        }

	       
	        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
	            return true;

	        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
	            return true;

	        return false;
	    }

	    static void printBoard() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                char val = (board[i][j] == '\0') ? '-' : board[i][j];
	                System.out.print(val + " ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }
	}

