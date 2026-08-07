import java.util.Scanner;

class SumThread extends Thread{
    int arr[][];
    int m;
    int n;

    SumThread(int arr[][],int m,int n){
        this.arr = arr;
        this.m=m;
        this.n=n;
    }

    public void run(){
            int sum = 0;
            for(int i=0;i<n;i++){
                sum+=arr[m][i];
            }
            System.out.println("Sum of ("+m+") Row = "+sum);
        
    }
}

public class C {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size m x n by space sepreted = ");
        int m = sc.nextInt();
        int n = sc.nextInt();


        int arr[][] = new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print("Enter element = ");
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0;i<m;i++){
            new SumThread(arr, i, n).start();
        }

    }
}
