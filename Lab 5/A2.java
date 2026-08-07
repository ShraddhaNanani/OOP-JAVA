import java.util.Scanner;

public class A2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[4];

        for(int i=0 ;i<arr.length;i++){
            System.out.print("Enter element = ");
            arr[i] = sc.nextInt();
        }
        float sum = 0;
        for(int i=0 ;i<arr.length;i++){
            sum+=arr[i];
        }

        System.out.println("avg = "+(sum/arr.length));
    }
}
