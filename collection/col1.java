import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.Random;
class col1 {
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
        } while (choice != 12);
        System.out.println("Program terminated.");
    }
    static void printMenu() {
        System.out.println("\nInteger ArrayList Operations Menu");
        System.out.println("1. Insert element");
        System.out.println("2. Delete element at index");
        System.out.println("3. Display element at 2nd index (index 2)");
        System.out.println("4. Print size of list");
        System.out.println("5. Check if element exists");
        System.out.println("6. Clear the list");
        System.out.println("7. Sort the list");
        System.out.println("8. Reverse the list");
        System.out.println("9. Shuffle the list");
        System.out.println("10. Find minimum element");
        System.out.println("11. Find maximum element");
        System.out.println("12. display list");
    }

    static void handleChoice(int choice) {
        if (choice == 1) {
            insertElement();
        } 
        else if (choice == 2) {
            deleteElement();
        } 
        else if (choice == 3) {
            displaySecondIndex();
        } 
       
        else if (choice == 4) {
            printSize();
        }
         else if (choice == 5) {
            checkContains();
        }
         else if (choice == 6) {
            clearList();
        }
         else if (choice == 7) {
            sortList();
        }
         else if (choice == 8) {
            reverseList();
        }
         else if (choice == 9) {
            shuffleList();
        }
         else if (choice == 10) {
            findMin();
        }
         else if (choice == 11) {
            findMax();
        } else if (choice == 12) {
            System.out.println("Array contents:");
            for (Integer i : list) {
                System.out.println(i);
            }
        } 
        else {
            System.out.println("Invalid choice. Please select from 1 to 12.");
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

    static void deleteElement() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        System.out.print("Enter index to delete (0 to " + (list.size() - 1) + "): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a valid index: ");
            scanner.next();
        }
        int index = scanner.nextInt();
        if (index < 0 || index >= list.size()) {
            System.out.println("Index out of bounds.");
        } else {
            int removed = list.remove(index);
            System.out.println("Removed element " + removed + " from index " + index + ".");
        }
    }

    static void displaySecondIndex() {
        if (list.size() > 2) {
            System.out.println("Element at index 2: " + list.get(2));
        } else {
            System.out.println("List does not have a second index (requires at least 3 elements).");
        }
    }

    static void printSize() {
        System.out.println("Current size of the list: " + list.size());
    }

    static void checkContains() {
        System.out.print("Enter integer to search: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        if (list.contains(value)) {
            System.out.println(value + " is present in the list.");
        } else {
            System.out.println(value + " is NOT present in the list.");
        }
    }

    static void clearList() {
        list.clear();
        System.out.println("All elements cleared from the list.");
    }

    static void sortList() {
        Collections.sort(list);
        System.out.println("List sorted in ascending order: " + list);
    }

    static void reverseList() {
        Collections.reverse(list);
        System.out.println("List reversed: " + list);
    }

    static void shuffleList() {
        Collections.shuffle(list, new Random());
        System.out.println("List shuffled: " + list);
    }

    static void findMin() {
        if (list.isEmpty()) {
            System.out.println("List is empty. No minimum value.");
            return;
        }
        int min = Collections.min(list);
        System.out.println("Minimum element: " + min);
    }

    static void findMax() {
        if (list.isEmpty()) {
            System.out.println("List is empty. No maximum value.");
            return;
        }
        int max = Collections.max(list);
        System.out.println("Maximum element: " + max);
    }
}