public class Task1_1 {
    public static void main(String[] args) {
        Printable printable = () -> System.out.println("Hello from lambda!");

        printable.print();

        Printable greeting = () -> System.out.println("Привет, мир!");
        greeting.print();
    }
}