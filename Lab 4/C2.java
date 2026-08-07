import java.util.Scanner;

public class C2{
	public static void main(String[] args){
        
        C2 obj=new C2();
        
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
		boolean ans = obj.isPrime(x);

        if(ans){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
        
	}
    boolean isPrime(int x){
            for(int j=2;j<x;j++){
                if(x%j == 0){
                    return false;
                }
            }
            return true;
            
        }
	}
