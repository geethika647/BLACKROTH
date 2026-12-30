import java.util.Scanner;
class Constructor
{
    int id;
    String name;
    int age;
    Constructor( int a)
    {
        id=a;
    }
    Constructor(int a,String b)
    {
        id=a;
        name=b;
    }
    Constructor(int a,String b,int c)
    {
        id=a;
        name=b;
        age=c;
    }
    void display()
    {
        System.out.println("the id number is"+id);
        System.out.println("The name is"+name);
        System.out.println("The age is"+age);
    }
}
    public class Info
    {
        public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
        System.out.println("enter the id");
        int id=sc.nextInt();
                System.out.println("Enter the name");
                sc.nextLine();
                String name=sc.nextLine();
                System.out.println("Enter the age" );
                  int age=sc.nextInt();
                  Constructor c1=new Constructor(id);
                  Constructor c2=new Constructor(id,name);
                  Constructor c3=new Constructor(id,name,age);
                  c1.display();
                  c2.display();
                  c3.display();

        }
    }
