import java.util.Scanner;
class Person {
	String name;
	int age;
    String dob;
	Person(String name, int age, String dob) {
		this.name = name;
		this.age = age;
        this.dob = dob;
	}
	void displayPerson() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
        System.out.println("Date of Birth: " + dob);
	}
	void changeAge(int newAge) {
		age = newAge;
	}
}
class Student extends Person {
    String uni;
	String course;
	int sapid;
	Student(String name, int age, String dob, String uni, String course, int sapid) {
		super(name, age, dob);
		this.uni = uni;
		this.course = course;
		this.sapid = sapid;
	}
	void displayStudent() {
		displayPerson();
		System.out.println("University: " + uni);
		System.out.println("Course: " + course);
		System.out.println("SAP ID: " + sapid);
	}
}
public class inheritance {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter name ");
		String name = scanner.nextLine();
		System.out.print("Enter age ");
		int age = scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter dob ");
		String dob = scanner.nextLine();
		System.out.print("Enter uni ");
		String uni = scanner.nextLine();
		System.out.print("Enter course ");
		String course = scanner.nextLine();
		System.out.print("Enter SAP ID ");
		int sapid = scanner.nextInt();
		Student student = new Student(name, age, dob, uni, course, sapid);
		student.displayStudent();
		scanner.nextLine();
		System.out.print("Do you want to change age? (y/n) ");
		String choice = scanner.nextLine();
		if (choice.equalsIgnoreCase("y")) {
			System.out.print("Enter age ");
			int newAge = scanner.nextInt();
			student.changeAge(newAge);
			System.out.println("done");
			student.displayStudent();
		} else {
			System.out.println("bye");
		}
	}
}