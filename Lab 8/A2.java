class Class{
	static int count = 0;
	public Class(){
		count++;
	}
}
public class A2{
	public static void main(String[] args){
		Class c1=new Class();
		Class c2=new Class();
		Class c3=new Class();
		Class c4=new Class();
		Class c5=new Class();
		
		System.out.print("number of Object = "+c1.count);
	}
}