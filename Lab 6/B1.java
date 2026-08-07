import java.util.Scanner;

class ArrayOperation{

    int[] arr = new int[5];
    
    Scanner sc = new Scanner(System.in);

    ArrayOperation(){
        for(int i=0 ;i<arr.length;i++){
            System.out.print("Enter arr element = ");
            arr[i] = sc.nextInt();
        }
    }

    void sortArray(){
        for(int i=0 ; i<arr.length-1 ;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    void searchArray(){
        System.out.print("Enter element for search = ");
        int element = sc.nextInt();

        for(int i=0 ;i<arr.length;i++){
            if(arr[i]==element){
                System.out.println("Element "+element+" found at "+i+" index");
                return;
            }
        }

        System.out.println("Element "+element+" Not found");
    }

    void sumArray(){
        int sum = 0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("Sum = "+sum);
    }

    void avgArray(){
        int sum = 0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("Avg = "+(sum/arr.length));
    }

    void printArray(){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+",");
        }
        System.out.println();
    }
}

public class B1 {
    public static void main(String[] args){
        ArrayOperation AO = new ArrayOperation();

        AO.printArray();
        AO.sortArray();
        System.out.print("Sorted arr = ");
        AO.printArray();
        AO.searchArray();
        AO.sumArray();
        AO.avgArray();
    }
}
