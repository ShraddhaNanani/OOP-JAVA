import java.util.Scanner;

public class B1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of an array = ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i=0 ;i<size;i++){
            System.out.print("Enter element = ");
            arr[i] = sc.nextInt();
        }
        
        int[] copyArr = new int[size];

        for(int i=0 ;i<size;i++){
            copyArr[i] = arr[i];
        }

        System.out.print("Array = ");
        for(int i=0 ;i<size;i++){
            System.out.print(arr[i]+",");
        }
        System.out.println();
        System.out.print("Copy array = ");
        for(int i=0 ;i<size;i++){
            System.out.print(copyArr[i]+",");
        }
    }
}
