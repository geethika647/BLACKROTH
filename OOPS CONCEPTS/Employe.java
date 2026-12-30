import java.util.Scanner;
class Details
{
    int id;
    String Name;
    int sal;
    void display()
    {
    System.out.println(id);
    System.out.println(Name);
    System.out.println(sal);
    }
}
public class Employe{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
Details d1=new Details();
System.out.println("Enter the student id");
d1.id=sc.nextInt();
System.out.println("Enter the name of teh student");
d1.Name=sc.next();
System.out.println("Enter the salary");
d1.sal=sc.nextInt();
d1.display();
}
}
