import java.util.Scanner;

class Cube{
    double height;
    double width;
    double depth;

    void getter(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height = ");
        double height = sc.nextDouble();

        System.out.print("Enter width = ");
        double width = sc.nextDouble();

        System.out.print("Enter depth = ");
        double depth = sc.nextDouble();

        this.setter(height,width,depth);
    }

    void setter(double height,double width,double depth){
        this.height = height;
        this.width = width;
        this.depth = depth;
    }

    void volume(){
        System.out.println("Volume = "+(height*width*depth));
    }
}
public class A2 {
    public static void main(String[] args){
        
        Cube[] Cube = new Cube[2];

        for(int i=0 ; i<Cube.length ; i++){
            Cube[i] = new Cube();
            Cube[i].getter();
        }

        for(int i=0 ;i<Cube.length;i++){
            System.out.print((i+1)+" cube ");
            Cube[i].volume();
        }

    }
}
