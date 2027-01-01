public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void introduce() {
        System.out.println("Person: " + name);
    }
}

class Student extends Person {
    private String group;

    public Student(String name, String group) {
        super(name);
        this.group = group;
    }

    @Override
    public void introduce() {
        System.out.println("Student: " + getName() + ", group: " + group);
    }
}
