import java.util.HashMap;
import java.util.Scanner;

class colmap {
    static HashMap<Integer, String> map = new HashMap<>();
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
        } while (choice != 5);
        System.out.println("Program terminated.");
    }
    static void printMenu() {
        System.out.println("\nStudent HashMap Operations Menu");
        System.out.println("1. Insert student (SAPID, Name)");
        System.out.println("2. Display all students");
        System.out.println("3. Remove student by SAPID");
        System.out.println("4. Update student name by SAPID");
        System.out.println("5. Exit");
    }
    static void handleChoice(int choice) {
        if (choice == 1) {
            insertStudent();
        } else if (choice == 2) {
            displayStudents();
        } else if (choice == 3) {
            removeStudent();
        } else if (choice == 4) {
            updateStudent();
        } else if (choice == 5) {
            System.out.println("Program terminated.");
        } else {
            System.out.println("Invalid choice. Please select from 1 to 5.");
        }
    }
    static void insertStudent() {
        System.out.print("Enter SAPID (integer): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer SAPID: ");
            scanner.next();
        }
        int sapid = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        map.put(sapid, name);
        System.out.println("Student with SAPID " + sapid + " added.");
    }
    static void displayStudents() {
        if (map.isEmpty()) {
            System.out.println("No students in the map.");
            return;
        }
        System.out.println("\nStudent Records:");
        for (HashMap.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("SAPID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
    static void removeStudent() {
        if (map.isEmpty()) {
            System.out.println("No students in the map to remove.");
            return;
        }
        System.out.print("Enter SAPID to remove: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer SAPID: ");
            scanner.next();
        }
        int sapid = scanner.nextInt();
        if (map.containsKey(sapid)) {
            String removedName = map.remove(sapid);
            System.out.println("Removed student with SAPID " + sapid + " (Name: " + removedName + ").");
        } else {
            System.out.println("Student with SAPID " + sapid + " not found.");
        }
    }
    static void updateStudent() {
        if (map.isEmpty()) {
            System.out.println("No students in the map to update.");
            return;
        }
        System.out.print("Enter SAPID to update: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter an integer SAPID: ");
            scanner.next();
        }
        int sapid = scanner.nextInt();
        scanner.nextLine(); 
        if (map.containsKey(sapid)) {
            System.out.print("Enter new Name: ");
            String newName = scanner.nextLine();
            map.put(sapid, newName);
            System.out.println("Updated student with SAPID " + sapid + " to Name: " + newName);
        } else {
            System.out.println("Student with SAPID " + sapid + " not found.");
        }
    }
}