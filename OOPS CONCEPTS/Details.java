import java.util.Scanner;
class Employe
{
    int id;
    int age;
    int sal;
    void display()
    {
    System.out.println(id);
    System.out.println(age);
    System.out.println(sal);
    }
}
public class Details
{
    public static void main(String ars[])
    {
Scanner sc=new Scanner(System.in);
Employe[]e1=new Employe[5];
for(int i=0;i<5;i++)
{
    e1[i]=new Employe();
    System.out.println("Enter the studednt id");
    e1[i].id=sc.nextInt();
    System.out.println("enter the salary");
    e1[i].sal=sc.nextInt();
    System.out.println("Enter the age");
    e1[i].age=sc.nextInt();
}
for(int i=0;i<5;i++)
{
    e1[i].display();
}
    }
}