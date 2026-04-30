package titactoeapp;

public class uc10 {
	static boolean isDraw() {

	    for (int i = 0; i < 3; i++) {
	        for (int j = 0; j < 3; j++) {
	            char[][] board = null;
				if (board[i][j] == '\0') {
	                return false;
	            }
	        }
	    }

	    return !checkWin('X') && !checkWin('O');
	}

	private static boolean checkWin(char c) {
		// TODO Auto-generated method stub
		return false;
	}

}
