package t2;

public class Main {

    public static void main(String[] args) {

        Developer dev = new Developer("Arjun", 201);
        Tester tester = new Tester("Meena", 202);

        dev.work();
        tester.work();
    }
}