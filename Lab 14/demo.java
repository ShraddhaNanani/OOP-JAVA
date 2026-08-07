import java.io.FileInputStream;
import java.io.FileOutputStream;

public class demo {
    public static void main(String[] args) {
        try{
            FileInputStream fi = new FileInputStream("demo.txt");

            int ch;

            
            while((ch = fi.read()) != -1){
                System.out.print((char)ch);
            }

            fi.close();

            String s = "djkeurevfryevftrf";

            FileOutputStream fo = new FileOutputStream("out.txt");

            byte b[] = s.getBytes();

            fo.write(b);
            fo.close();





        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
