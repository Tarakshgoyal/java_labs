import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

class colset {
    static HashSet<Integer> set = new HashSet<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            handleChoice(choice);
        } while (choice != 3);
    }

    static void printMenu() {
        System.out.println("\nInteger HashSet Operations Menu");
        System.out.println("1. Insert element");
        System.out.println("2. Display set");
        System.out.println("3. Exit");
    }

    static void handleChoice(int choice) {
        if (choice == 1) {
            insertElement();
        } else if (choice == 2) {
            displaySet();
        } else if (choice == 3) {
            System.out.println("Program terminated.");
        } else {
            System.out.println("Invalid choice. Please select from 1 to 3.");
        }
    }

    static void insertElement() {
        System.out.print("Enter integer to insert: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        set.add(value);
        System.out.println(value + " added to the set.");
    }

    static void displaySet() {
        if (set.isEmpty()) {
            System.out.println("Set is empty.");
            return;
        }
        System.out.println("Set contents:");
        for (Integer i : set) {
            System.out.println(i);
        }
    }
}