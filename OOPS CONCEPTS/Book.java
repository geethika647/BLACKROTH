import java.util.Scanner;
class Details
{
    int cost;
        String name;
    void display()
    {
        System.out.println(cost);
        System.out.println(name);
    }
}
public class Book {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
Details[]d1=new Details[3];
for(int i=0;i<3;i++)
{
    d1[i]=new Details();
    System.out.println("Enter te book cost");
    d1[i].cost=sc.nextInt();
    System.out.println("Enter the book name");
    d1[i].name=sc.next();
}
for(int i=0;i<3;i++)
{
    d1[i].display();
}
    }
}
