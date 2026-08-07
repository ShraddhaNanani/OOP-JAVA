import java.util.Scanner;

class BankAccount{
    long accountNo;
    double balance;
    static String bankName;
    static float intrestRate;

    static void setStaticVariable(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bank name = ");
        bankName = sc.next();
        
        System.out.print("Enter intrest rate = ");
        intrestRate = sc.nextFloat();
    }

    void setDetails(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number = ");
        accountNo = sc.nextLong();

        System.out.print("Enter balance = ");
        balance = sc.nextDouble();
    }

    void printdetails(){
        System.out.println();
        System.out.println("<-----Bank details----->");
        System.err.println("Bank name = "+bankName);
        System.err.println("Intrest rate = "+intrestRate);
        System.err.println("Account no. =  "+accountNo);
        System.err.println("Balance = "+balance);
        System.out.println();
    }
}

public class A3 {
    public static void main(String[] args){
        BankAccount.setStaticVariable();

        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount();
        BankAccount b3 = new BankAccount();

        b1.setDetails();
        b2.setDetails();
        b3.setDetails();

        b1.printdetails();
        b2.printdetails();
        b3.printdetails();
    }
}
