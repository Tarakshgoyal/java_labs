abstract class Vehicle {
    abstract void start();
}
class Car extends Vehicle {   
    void start() {
        System.out.println("Car starts with key.");
    }
}
class abstract4 {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.start();
    }
}