import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class col2 {
    static ArrayList<Integer> list = new ArrayList<>();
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
        } while (choice != 4);
        System.out.println("Program terminated.");
    }
    static void printMenu() {
        System.out.println("\nInteger ArrayList Operations Menu");
        System.out.println("1. Insert element");
        System.out.println("2. Display list");
        System.out.println("3. Perform iterator operations");
        System.out.println("4. Exit");
    }
    static void handleChoice(int choice) {
        if (choice == 1) {
            insertElement();
        } else if (choice == 2) {
            displayList();
        } else if (choice == 3) {
            performIteratorOperations();
        } else if (choice == 4) {
            System.out.println("Program terminated.");
        } else {
            System.out.println("Invalid choice. Please select from 1 to 4.");
        }
    }
    static void insertElement() {
        System.out.print("Enter integer to insert: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        list.add(value);
        System.out.println(value + " added to the list.");
    }
    static void displayList() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.println("List contents:");
        for (Integer i : list) {
            System.out.println(i);
        }
    }
    static void performIteratorOperations() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Cannot perform iterator operations.");
            return;
        }
        Iterator<Integer> iterator = list.iterator();
        System.out.println("\nIterator Operations");
        System.out.println("1. Display ");
        System.out.println("2. Remove ");
        System.out.print("Enter your choice: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("Displaying all elements:");
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        } else if (choice == 2) {
            System.out.print("Enter value to remove: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter an integer: ");
                scanner.next();
            }
            int toRemove = scanner.nextInt();
            boolean found = false;
            while (iterator.hasNext()) {
                if (iterator.next() == toRemove) {
                    iterator.remove();
                    found = true;
                    System.out.println("Element " + toRemove + " removed.");
                }
            }
            if (!found) {
                System.out.println("Element " + toRemove + " not found in the list.");
            }
            System.out.println("Current list:");
            displayList();
        } else {
            System.out.println("Invalid choice.");
        }
    }
}