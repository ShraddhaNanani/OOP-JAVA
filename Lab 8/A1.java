import java.util.Scanner;
class time{
	int hour;
	int minute;
	int second;

	time(){

	}
	
	time(int hour,int minute,int second){
		this.hour=hour;
		this.minute=minute;
		this.second=second;
	}
	time addtime(time t1,time t2){
		time t3=new time();
		t3.hour=t1.hour+t2.hour;
		t3.minute=t1.minute+t2.minute;
		t3.second=t1.second+t2.second;

		while (t3.second>=60) {
			t3.minute++;
			t3.second-=60;
		}
		while(t3.minute>=60){
			t3.hour++;
			t3.minute-=60;
		}
		return t3;
	}
}
public class A1{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

		System.out.print("enter hour = ");
		int h1=sc.nextInt();
		System.out.print("enter minute = ");
		int m1=sc.nextInt();
		System.out.print("enter second = ");
		int s1=sc.nextInt();

		time t1=new time(h1,m1,s1);



		System.out.print("enter hour = ");
		int h2=sc.nextInt();
		System.out.print("enter minute = ");
		int m2=sc.nextInt();
		System.out.print("enter second = ");
		int s2=sc.nextInt();

		time t2=new time(h2,m2,s2);


		time t3=new time();
		t3 = t3.addtime(t1, t2);

		System.out.print(t3.hour+":"+t3.minute+":"+t3.second);

	}
}