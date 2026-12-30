
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Sorting {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();
        System.out.println("Enter number of students:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student name:");
            students.add(sc.nextLine());
        }

        Collections.sort(students);

        System.out.println("Sorted student names:");
        System.out.println(students);
    }
}
