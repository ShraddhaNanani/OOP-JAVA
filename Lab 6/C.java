import java.util.Scanner;

class StringOperation{
    String str;

    StringOperation(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String = ");
        str = sc.nextLine();
    }

    void lengthOfString(){
        System.out.println("Length = "+str.length());

        // System.out.println("Second half String = "+str.substring(str.length()/2));

        for(int i=str.length()/2;i<str.length();i++){
            System.err.print(str.charAt(i));
        }
    }
}

public class C {
    public static void main(String[] args){

        StringOperation SO = new StringOperation();
        SO.lengthOfString();
    }
}
