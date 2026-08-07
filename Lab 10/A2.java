/*
    Write a Java program to create an abstract class BankAccount with abstract methods 
deposit() and withdraw(). Create subclasses: SavingsAccount and CurrentAccount that 
extend the BankAccount class and implement the respective   methods to handle 
deposits and withdrawals for each account type.
*/

abstract class BankAccount{
    abstract void deposit();
    abstract void withdraw();
}

class SavingsAccount extends BankAccount{
    void deposit(){
        System.out.println("Deposit method call from SavingAccount class");
    }
    void withdraw(){
        System.out.println("Withdeaw method call from SavingAccount class");
    }
}

class CurrentAccount extends BankAccount{
    void deposit(){
        System.out.println("Deposit method call from CurrentAccount class");
    }
    void withdraw(){
        System.out.println("Withdeaw method call from CurrentAccount class");
    }
}

public class A2 {
    public static void main(String[] args){
        BankAccount SA = new SavingsAccount();
        SA.deposit();
        SA.withdraw();

        BankAccount CA = new CurrentAccount();
        CA.deposit();
        CA.withdraw();
    }
}
