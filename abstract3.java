abstract class Animal {
    abstract void sound();
}
class abstract3 {
    public static void main(String[] args) {
        Animal obj = new Animal();
        System.out.println("Abstract class cannot be instantiated.");
    }
}