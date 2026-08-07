import java.util.Scanner;
public class A4 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number");
        double a=sc.nextDouble();

        double count=0;

        for(int i=2;i<a;i++){
            

            if(a%2==0){
                count++;
            }
        }
        if(count==0){
           System.out.println("Prime number");
        } 
        else
        System.out.println("Not Prime number");

    }
}