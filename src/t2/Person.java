package t2;

public class Person {

    private String name;

    public Person(String name) {
        this.name = name;
        System.out.println("Person created");
    }

    public String getName() {
        return name;
    }
}