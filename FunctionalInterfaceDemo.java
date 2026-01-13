@FunctionalInterface
interface Greeting {
    void sayHello();
}

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        Greeting g = () -> System.out.println("Hello, Welcome to Java 8!");
        g.sayHello();
    }
}
