import java.util.Scanner;
class Student
{
    private int age;

void setAge(int a){

    age=a;
}


int getAge()
{
return age;
}
}
public class SG
{
    public static void main(String args[])
    {
Scanner sc=new Scanner(System.in);
Student s=new Student();
System.out.println("Enter the age");
int age=sc.nextInt();
s.setAge(age);
System.out.println("the age is"+s.getAge());
    }
}


