/*
    * * * * * 
     # # # #  
      * * *  
       # #  
        * 
*/

import java.util.Scanner;

public class B1_4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of row = ");
        int row = sc.nextInt();

        for(int i=1;i<=row;i++){
            for(int k=row-1;k>=row-i;k--){
                System.out.print(" ");
            }

            for(int j=row;j>=i;j--){
                if(i%2==0){
                    System.out.print("# ");
                }
                else System.out.print("* ");
            }

            System.out.println();
        }
        sc.close();
    }
}
