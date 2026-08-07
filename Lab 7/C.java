import java.util.Scanner;
class complex_number{
	float real;
	float imaginary;

	complex_number(){
		this.real=1;
		this.imaginary=1;		
	}
	complex_number(float real,float imaginary){
		this.real=real;
		this.imaginary=imaginary;
	}
	void add(complex_number c1,complex_number c2){
		complex_number c3=new complex_number();
		c3.real=c1.real+c2.real;
		c3.imaginary=c1.imaginary+c2.imaginary;
		System.out.println(c3.real);
		System.out.println(c3.imaginary);
	}
}
public class C{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		float real,imaginary;
		System.out.print("enter real part = ");
		real = sc.nextFloat();
		System.out.print("enter imaginary part = ");
		imaginary = sc.nextFloat();
		complex_number c1=new complex_number(real,imaginary);
		complex_number c2=new complex_number();
		// complex_number c3=new complex_number();
		c2.add(c1,c2);

	}
}