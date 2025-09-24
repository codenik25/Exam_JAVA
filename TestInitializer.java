class Initializer {
    static int initialValue;

    static {
        initialValue = 1000;
        System.out.println("Static block executed! Initial value set to " + initialValue);
    }
}

public class TestInitializer {
    public static void main(String[] args) {
        System.out.println("Value before creating object: " + Initializer.initialValue);
        Initializer obj = new Initializer(); // object creation
        System.out.println("Value after creating object: " + Initializer.initialValue);
    }
}
