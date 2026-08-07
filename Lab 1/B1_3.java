/*
          d 
         d a 
        d a r 
       d a r s 
      d a r s h 
     d a r s h a 
    d a r s h a n
*/

import java.util.Scanner;

public class B1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String = ");
        String str = sc.next();

        for(int i=1;i<=str.length();i++){
            for(int k=1 ; k<=str.length()-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(str.charAt(j-1)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
