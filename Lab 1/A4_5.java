/*
        *
       * *
      * * *
     * * * *
    * * * * * 
     * * * * 
      * * * 
       * * 
        *
*/

import java.util.Scanner;

public class A4_5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of row ( >= 3 )= ");
        int row = sc.nextInt();

        for(int i=1;i<=row/2+1;i++){
            for(int k=1;k<=row/2+1-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.err.println();
        }

        for(int i=1;i<=row/2;i++){
            for(int k = 1;k<=i;k++){
                System.err.print(" ");
            }
            for(int j=row/2;j>=i;j--){
                System.err.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
