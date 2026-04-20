package titactoeapp;

import java.util.Scanner;

public class uc3 {
	 public static int getUserInput() {
	        Scanner scanner = new Scanner(System.in);
	        int slot;

	        System.out.print("Enter a slot number (1-9): ");
	        slot = scanner.nextInt();

	        // Validate input
	        while (slot < 1 || slot > 9) {
	            System.out.print("Invalid input! Enter a number between 1 and 9: ");
	            slot = scanner.nextInt();
	        }

	        return slot;
	    }

	    public static void main(String[] args) {
	        int userSlot = getUserInput();
	        System.out.println("You selected slot: " + userSlot);
	    }

}
