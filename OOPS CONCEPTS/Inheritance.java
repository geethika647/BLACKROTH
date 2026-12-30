import java.util.Scanner;
class Employe
{
    int id;
    int age;
    void display()
    {
        System.out.println("The id is"+id);
        System.out.println("The age is"+age);
    }
}
    class E1 extends Employe
    {
        int sal;
        
        void showSal()
        {
        System.out.println("the sal is"+sal);
    }
}
public class Inheritance
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        E1 i1=new E1();
    System.out.println("Enter the id");
    i1.id=sc.nextInt();
    System.out.println("Enter the age");
    i1.age=sc.nextInt();
    System.out.println("Enter the salary");
    i1.sal=sc.nextInt();
i1.display();
i1.showSal();
    }
}

