import java.util.Scanner;
interface Student
{
    void Age();
}
interface Student1
{
    void Cost();
}
class Student3 implements Student, Student1
{
    public void Age()
    {
        System.out.println("The age");
    }
    public void Cost()
    {
        System.out.println("The Cost");
    }
}
public class Multiple
{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    Student3 s=new Student3();
    s.Age();
    s.Cost();
}
}