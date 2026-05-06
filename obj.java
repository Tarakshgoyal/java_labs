import java.util.Scanner;
class Person {
	String name;
	int age;
	int sap;
	String address;
	Person(Scanner sc) {
		System.out.print("Enter name: ");
		this.name = sc.nextLine();
		System.out.print("Enter age: ");
		this.age = sc.nextInt();
		System.out.print("Enter sap: ");
		this.sap = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter address: ");
		this.address = sc.nextLine();
	}
	Person(String name, int age, int sap, String address) {
		this.name = name;
		this.age = age;
		this.sap = sap;
		this.address = address;
	}
	void updateAddress(Scanner sc) {
		System.out.print("Enter new address: ");
		this.address = sc.nextLine();
	}
	void printDetails() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Sap: " + sap);
		System.out.println("Address: " + address);
	}
}
class obj {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Person p1 = new Person(sc);
		Person p2 = new Person("Taraksh", 18, 590011425, "Delhi");
		System.out.println("Person1:");
		p1.printDetails();
		System.out.println("Update ");
		p1.updateAddress(sc);
		System.out.println("hogia update:");
		p1.printDetails();
		System.out.println("Person2:");
		p2.printDetails();
		sc.close();
	}
}