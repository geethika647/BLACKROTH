import java.util.Scanner;
abstract class A
{
abstract void show();
}
class B
{
    int age;
    void show()
    {
        System.out.println("the age is"+age );
    }

}
public class Abstraction
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        B b1=new B();
        System.out.println("Enter the age");
        b1.age=sc.nextInt();
        b1.show();
    }
}