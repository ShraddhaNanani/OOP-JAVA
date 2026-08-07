/*
        *
       * *
      * * *
     * * * *
    * * * * *
*/

import java.util.Scanner;

public class A4_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of row = ");
        int row = sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int k=1;k<=row-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
