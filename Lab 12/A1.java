import java.util.Scanner;

public class A1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("<---Arithmetic Exception--->");
        System.out.print("Enter number = ");
        int a=sc.nextInt();
        System.out.print("Enter number = ");
        int b=sc.nextInt();
        try{
            System.out.println("a/b = "+a/b);
        }
        catch(ArithmeticException e){
            System.out.println("Here, Exception occure");
            System.out.println("a/0 where a = any number is undefined");
            System.out.println();
            e.printStackTrace();
        }
        System.out.println("<---ArrayIndexOutOfBoundsException--->");
        try{
            int arr[] = new int [5];
            for(int i=0;i<10;i++){
                arr[i] = i;
                System.out.print(arr[i]+" , ");
            }
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println();
            System.out.println();
            e.printStackTrace();
        }
    }
}
