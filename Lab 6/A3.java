import java.util.Scanner;

class BankDemo{
    int  accNo;
    String accType;
    double balance;

    void getter(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter acc. no = ");
        int accNo = sc.nextInt();

        System.out.print("Enter acc. Type = ");
        String accType = sc.next();

        System.out.print("Enter balance = ");
        double balance = sc.nextDouble();

        this.setter(accNo, accType, balance);
    }

    void setter(int accNo,String accType,double balance){
        this.accNo = accNo;
        this.accType = accType;
        this.balance = balance;
    }

    void print(){
        System.out.println();
        System.out.println("Account No. = "+accNo);
        System.out.println("Account Type = "+accType);
        System.out.println("Account balance = "+balance);
        System.out.println();
    }
}

public class A3 {
    public static void main(String[] args){
        BankDemo[] BankDemo = new BankDemo[3];

        for(int i=0 ; i<BankDemo.length ; i++){
            BankDemo[i] = new BankDemo();
            BankDemo[i].getter();
        }

        for(int i=0 ;i<BankDemo.length;i++){
            BankDemo[i].print();
        }
    }
}
