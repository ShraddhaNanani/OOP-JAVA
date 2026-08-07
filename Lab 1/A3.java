import java.util.Scanner;

public class A3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size = ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        
        for(int i=0;i<size;i++){
            System.out.print("Enter number = ");
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        for(int i=0;i<size;i++){
            if(arr[i]%2==0){
                sum+=arr[i];
            }
        }

        System.out.println("Sum of even number is = "+sum);
        sc.close();
    }
}
