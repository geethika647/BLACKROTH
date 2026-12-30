class Student {
    private int id = 101;
    int age = 22;
    protected int marks = 85;
    public String name = "Geethika";
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Name: " + name);
    }
}
public class Modifiers {
    public static void main(String[] args) {
        Student s = new Student();
         s.display();
    }
}