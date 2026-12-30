
import java.util.HashSet;
import java.util.Scanner;

public class UniqueNumbers {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> numbers = new HashSet<>();

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();
         for (int i = 0; i < n; i++) 
         {
            System.out.println("Enter a number:");
            int num = sc.nextInt();
             numbers.add(num);
        }

        System.out.println("Unique numbers:");
        System.out.println(numbers);
    }
}
