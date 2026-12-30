import java.util.Scanner;
class Calculator {
    void add(int a, int b) 
    {
        System.out.println("Sum of two numbers: " + (a + b));
    }
    void add(int a, int b, int c) 
    {
        System.out.println("Sum of three numbers: " + (a + b + c));
    }
    void add(double a, double b)
    {
        System.out.println("Sum of decimal numbers: " + (a + b));
    }
}

public class Polymorphism {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Calculator c = new Calculator();

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        c.add(a, b);

        System.out.println("Enter three numbers:");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        c.add(x, y, z);

        System.out.println("Enter two decimal numbers:");
        double p = sc.nextDouble();
        double q = sc.nextDouble();
        c.add(p, q);

        sc.close();
    }
}