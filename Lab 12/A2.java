/*
    Write a program to create Account class, which is representing a bank account where 
we can deposit and withdraw money. If user need to withdraw money which exceed 
our minimum bank balance then it will not be allowed, and will throw  
InSufficientFundException(Custom Exception). Handle above exception and display 
proper error message.
 */

import java.util.Scanner;

class InSufficientFundException extends Exception{
    public InSufficientFundException(String s){
        super(s);
    }
}

class Account{
    double balance = 0;

    void deposit(double balance){
        this.balance+=balance;
    }

    void withdraw(double amount){
        try{
            if(balance-amount < 2500){
                throw new InSufficientFundException("Balance must be grater than 2500"); 
            }
            else{
                System.out.println(amount+" Withdraw successfuly");
                balance -= amount;
            }
        }
        catch(InSufficientFundException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}

public class A2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        double amount;
        Account bankAccount = new Account();

        while(true){
            System.out.println("Enter choice = ");
            System.out.println("1 for deposit");
            System.out.println("2 for withdraw");
            System.out.println("3 for exit");
            choice = sc.nextInt();

            switch(choice){
                case 1:{
                    System.out.println("Enter amount = ");
                    amount = sc.nextDouble();
                    bankAccount.deposit(amount);
                    break;
                }
                case 2:{
                    System.out.println("Enter amount = ");
                    amount = sc.nextDouble();
                    bankAccount.withdraw(amount);
                    break;
                }
                case 3:{
                    return;
                }
            }
        }   
    }
}
