import java.util.Scanner;

class array_operation {
    void rotat_arr(int[] arr,int size,int pivot){
        // for(int i=0 ; i<pivot;i++){
        //     for(int j=0;j<size-1;j++){
        //         int temp = arr[j];
        //         arr[j] = arr[j+1];
        //         arr[j+1] = temp;
        //     }
        // }

        int temp_arr[] = new int[size];
        int temp_arr_idx = 0;
        for(int i=pivot;i<size;i++){
            temp_arr[temp_arr_idx] = arr[i];
            temp_arr_idx++;
        }

        for(int i=0;i<pivot;i++){
            temp_arr[temp_arr_idx] = arr[i];
            temp_arr_idx++;
        }

        for(int i=0 ; i<size ;i++){
            arr[i] = temp_arr[i];
        }
    }

    void print(int arr[],int size){
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+",");
        }
        System.out.println();
    }
    void searchElement(int[] arr,int size,int element){
        for(int i=0;i<size;i++){
            if(arr[i]==element){
                System.out.println(element+" Element is found at index "+i);
                return;
            }
        }

        System.out.println(element+" Element not found in arr");
    }
}

public class C2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        array_operation AO = new array_operation();

        System.out.print("Enter number of element = ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.print("Enter number = ");
            arr[i] = sc.nextInt();
        }

        while(true){
            System.out.println("<-----Enter choice----->");
            System.out.println("1 for rotat arr");
            System.out.println("2 for print arr");
            System.out.println("3 for search element in arr");
            System.out.println("4 for exit");
            int choice = sc.nextInt();

            switch(choice){
                case 1:{
                    System.out.print("Enter pivot index = ");
                    int pivot = sc.nextInt();
                    AO.rotat_arr(arr, size, pivot);
                    break;
                }
                case 2:{
                    AO.print(arr, size);
                    break;
                }
                case 3:{
                    System.out.print("Enter element for search = ");
                    int element = sc.nextInt();
                    AO.searchElement(arr, size, element);
                    break;
                }
                case 4:
                    sc.close();
                    return;
            }
        }
    }
}
