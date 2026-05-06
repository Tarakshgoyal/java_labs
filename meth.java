class A {
	int x;
}

public class meth {
	static void changeAddress(A obj) {
		// This creates a NEW object, but only changes the LOCAL copy of the reference.
		obj = new A();
		obj.x = 99;
		System.out.println("Inside method  (new ref): " + System.identityHashCode(obj));
	}

	public static void main(String[] args) {
		A a = new A();
		a.x = 10;

		System.out.println("Before method (ref): " + System.identityHashCode(a));
		changeAddress(a);
		System.out.println("After method  (ref): " + System.identityHashCode(a));

		// Now actually change the reference in main:
		a = new A();
		a.x = 50;
		System.out.println("After reassign (ref): " + System.identityHashCode(a));
	}
}
