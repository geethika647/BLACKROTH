import java.util.Scanner;
public class Loops
{
     public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first value:");
        int A=sc.nextInt();
         System.out.println("Enter the second value:");
        int B=sc.nextInt();
         System.out.println("Enter the third value:");
        int C=sc.nextInt();
        if(A>B)
        {
            System.out.println("largest value:"+A);
            
        }
        else if(B>C)
        {
            System.out.println("largest value:"+B);
            
        }
        else if(C>A)
        {
            System.out.println("largest value:"+C);

        }
        else if(C>B)
        {
            System.out.println("largest value:"+C);
            
        }
        else if(B>A)
        {
            System.out.println("largest value:"+B);
            
        }
        else if(A>C)
        {
            System.out.println("largest value:"+A);
            
        }
    }
}
