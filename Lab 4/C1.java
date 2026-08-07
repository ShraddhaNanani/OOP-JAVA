
class ThreeDigitPrimeNumber{
	String printThreeDigitPrimeNumber(int number){
		if(number == 1000){
			return " ";
		}
		
		boolean flage = true;

		for(int i=2 ; i<number;i++){
			if(number%i == 0){
				flage = false;
				break;
			}
		}

		if(flage){
			return number + "," + printThreeDigitPrimeNumber(number+1);
		}

		return printThreeDigitPrimeNumber(number+1);
	}
}

public class C1{
	public static void main(String[] args){
		ThreeDigitPrimeNumber threeDigitPrimeNumber = new ThreeDigitPrimeNumber();

		String ans = threeDigitPrimeNumber.printThreeDigitPrimeNumber(100);

		System.out.println(ans);
	}
}