public class demo {
    public static void main(String[] args){
        
        demo d = new demo();

        int arr[] = d.array();

        System.err.println(arr[0]);
    }
    int[] array(){
        int arr[] = {1,2,3};

        return arr;
    }
}
