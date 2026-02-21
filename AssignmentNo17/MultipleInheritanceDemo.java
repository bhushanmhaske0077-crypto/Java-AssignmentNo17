
interface Father {
    void property();
}

interface Mother {
    void care();
}

class Child implements Father, Mother {

    public void property() {
        System.out.println("Child gets father's property");
    }

    public void care() {
        System.out.println("Child gets mother's care");
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.property();
        c.care();
    }
}


