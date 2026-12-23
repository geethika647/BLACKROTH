
import java.util.HashMap;
import java.util.Scanner;

public class Data{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter student ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter student name:");
            String name = sc.nextLine();

            students.put(id, name);
        }

        System.out.println("Student details:");
        System.out.println(students);
    }
}
