public class OverlodingDemo {


    void show(int a) {
        System.out.println("Integer value: " + a);
    }

    void show(double a) {
        System.out.println("Double value: " + a);
    }

    public static void main(String[] args) {
        OverlodingDemo obj = new OverlodingDemo();
        obj.show(10);
        obj.show(10.5);
    }
}