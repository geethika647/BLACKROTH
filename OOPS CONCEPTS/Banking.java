import java.util.Scanner;
class Bank 
{
    int num;
    String name;
    private double bal;
    Bank(int a, String n, double b) 
    {
        num = a;
        name = n;
        bal = b;
    }
    void setBal(double b)
     {
        bal = b;
    }
    double getBal()
     {
        return bal;
    }

    void deposit(double money) 
    {
        bal = bal + money;
        System.out.println("Updated Balance: " + bal);
    }

    void withdraw(double money)
     {
        if (money > bal)
         {
            System.out.println("Insufficient");
        } 
        else 
        {
            bal = bal - money;
            System.out.println("Remaining Balance: " + bal);
        }
    }
    void display() 
    {
        System.out.println("Account Number: " + num);
        System.out.println("Customer Name: " + name);
        System.out.println("Balance: " + getBal());
    }
}
class Savings extends Bank
 {
    double interestRate;
    Savings(int a, String n, double b, double rate)
     {
        super(a, n, b);
        interest = rate;
    }
    void displayInterest() 
    {
        System.out.println("Interest Rate: " + interest);
    }
    void display() 
    {
        System.out.println("Account Number: " + num);
        System.out.println("Customer Name: " + name);
        System.out.println("Balance: " + getBal());
        System.out.println("Interest Rate: " + interest);
    }
}
public class Banking
 {
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Account Number:");
        int num = sc.nextInt();
         sc.nextLine();
         System.out.println("Enter Customer Name:");
        String name = sc.nextLine();
        System.out.println("Enter Initial Balance:");
        double bal = sc.nextDouble();
        System.out.println("Enter Interest Rate:");
        double rate = sc.nextDouble();
        SavingsAccount s = new SavingsAccount(num, name, bal, rate);
        System.out.println("Enter Deposit Amount:");
        double money = sc.nextDouble();
        s.deposit(money);
        System.out.println("Enter Withdrawal Amount:");
        double amount = sc.nextDouble();
        s.withdraw(amount);
        System.out.println("Final Account Details:");
        s.display();
        }
}
