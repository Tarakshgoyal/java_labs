import java.util.Scanner;

public class person {
    private String name;
    private int age;
    private String city;
    private String sapid;
    public person(String name, int age, String city, String sapid) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.sapid = sapid;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getCity() {
        return city;
    }
    public String getSapid() {
        return sapid;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setSapid(String sapid) {
        this.sapid = sapid;
    }
    public void displayInfo() {
        System.out.println("\nPerson Information");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("Sapid: " + sapid);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        person[] persons = new person[100];
        int count = 0;
        int choice;
        
        while (true) {
            System.out.println("1. Add a Person");
            System.out.println("2. Display All Persons");
            System.out.println("3. Find and Display Person Info");
            System.out.println("4. Find and Modify City");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.println("\n Enter Person Details ");
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("Enter city: ");
                    String city = sc.nextLine();
                    
                    System.out.print("Enter sapid: ");
                    String sapid = sc.nextLine();
                    
                    persons[count] = new person(name, age, city, sapid);
                    count++;
                    System.out.println("\nPerson added successfully!");
                    break;
                    
                case 2:
                    if (count == 0) {
                        System.out.println("\nNo persons to display!");
                    } else {
                        System.out.println("\n All Persons Information ");
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nPerson " + (i + 1) + ":");
                            persons[i].displayInfo();
                        }
                    }
                    break;
                    
                case 3:
                    if (count == 0) {
                        System.out.println("\nNo persons available!");
                    } else {
                        System.out.print("\nEnter name to search: ");
                        String searchName = sc.nextLine().trim();
                        boolean found = false;
                        
                        for (int i = 0; i < count; i++) {
                            if (persons[i].getName().equalsIgnoreCase(searchName)) {
                                found = true;
                                System.out.println("\nPerson found!");
                                persons[i].displayInfo();
                                break;
                            }
                        }
                        
                        if (!found) {
                            System.out.println("\nPerson with name '" + searchName + "' not found!");
                        }
                    }
                    break;
                    
                case 4:
                    if (count == 0) {
                        System.out.println("\nNo persons available!");
                    } else {
                        System.out.print("\nEnter name to search: ");
                        String searchName = sc.nextLine().trim();
                        boolean found = false;
                        
                        for (int i = 0; i < count; i++) {
                            if (persons[i].getName().equalsIgnoreCase(searchName)) {
                                found = true;
                                System.out.println("\nPerson found!");
                                persons[i].displayInfo();
                                
                                System.out.print("\nEnter new city: ");
                                String newCity = sc.nextLine();
                                persons[i].setCity(newCity);
                                System.out.println("\nCity updated successfully!");
                                System.out.println("\nUpdated Information:");
                                persons[i].displayInfo();
                                break;
                            }
                        }
                        
                        if (!found) {
                            System.out.println("\nPerson with name '" + searchName + "' not found!");
                        }
                    }
                    break;
                    
                case 5:
                    System.out.println("\nThank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("\nInvalid choice!");
            }
        }
    }
}
