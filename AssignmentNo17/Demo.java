
interface Vehicle {
    void start();
}

class Car implements Vehicle {
    public void start() {
        System.out.println("Car starts with key");
    }
}

public class Demo {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
    }
}