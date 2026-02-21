
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        super.start();   // Call parent method
        System.out.println("Car starts with key");
    }

    public static void main(String[] args) {
        Car obj = new Car();
        obj.start();
    }
}