package tictactoeUC3;

import java.util.Scanner;

public class UC3{

    // Method to get user input
    public static int getUserInput(Scanner sc) {
        int slot;

        while (true) {
            System.out.print("Enter slot (1-9): ");

            // Check if input is integer
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // discard invalid input
                continue;
            }

            slot = sc.nextInt();

            // Check range
            if (slot < 1 || slot > 9) {
                System.out.println("Invalid slot! Enter between 1 and 9.");
            } else {
                return slot; // valid input
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int userSlot = getUserInput(sc);
        System.out.println("You selected slot: " + userSlot);

        sc.close();
    }
} 
