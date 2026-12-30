import java.util.Scanner;
class Animal
{
    String name;
    int age;
    void display()
    {
        System.out.println("age"+age);
        System.out.println("name"+name);
    }
}
class Dog extends Animal
{
    String breed;
    void showBreed()
    {
System.out.println("breed"+breed);
    }

}
class Cat extends Animal{
    String color;
    void showColor()
    {
        System.out.println("Color"+color);
    }
}
public class HInheritance
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        Dog d1=new Dog();
        Cat c1=new Cat();
        System.out.println("Name");
        d1.name=sc.nextLine();
        System.out.println("age");
        d1.age=sc.nextInt();
        System.out.println("breed");
        sc.nextLine();
        d1.breed=sc.nextLine();
       System.out.println("Enter Cat Name:");
        c1.name = sc.nextLine();
        System.out.println("Enter Cat Age:");
        c1.age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Cat Color:");
        c1.color = sc.nextLine();
        System.out.println("\nDog Details:");
        d1.display();
        d1.showBreed();
        System.out.println("\nCat Details:");
        c1.display();
        c1.showColor();
    }
}
