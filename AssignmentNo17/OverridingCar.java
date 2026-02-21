
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class OverridingCar extends Vehicle {
    @Override
    void start() {
        super.start();   
        System.out.println("Car starts with key");
    }

    public static void main(String[] args) {
        OverridingCar obj = new OverridingCar();
        obj.start();
    }
}