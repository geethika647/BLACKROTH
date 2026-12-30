import java.util.Scanner;
import java.util.ArrayList;
public class StudentList {
    public static void main(String args[]) 
    {
        ArrayList<String>student=new ArrayList<>();
        System.out.println("Enter the number of students :");
         Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<a;i++)
        {
            System.out.println("enter the student name");
            student.add(sc.nextLine());
        }
System.out.println("Names of the students:"+student);
    }
}
