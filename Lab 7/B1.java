import java.util.Scanner;
class count_vowel{
	void countVowel(){
		int i;
		char c;
		while(true){
			Scanner sc=new Scanner(System.in);

			System.out.print("enter Sentence (Note:Enter 'Quit' for exit)= ");
		    String Sentence=sc.nextLine();

		    if(Sentence.equals("Quit")){
		    	break;
		    }
		    else {
		    	int[] vowel={0,0,0,0,0};
		        for(i=0;i<Sentence.length();i++){
			        c=Sentence.charAt(i);
			        if(c=='a') vowel[0]++;
			        else if(c=='i') vowel[1]++; 
			        else if(c=='o') vowel[2]++; 
			        else if(c=='u') vowel[3]++; 
			        else if(c=='e') vowel[4]++;
		        }
		        System.out.println("vowel a="+vowel[0]);
		        System.out.println("vowel i="+vowel[1]);
		        System.out.println("vowel o="+vowel[2]);
		        System.out.println("vowel u="+vowel[3]);
		        System.out.println("vowel e="+vowel[4]);
		    }
		}
	}
}
public class B1{
	public static void main(String[] args){
		count_vowel cv=new count_vowel();
		cv.countVowel();
	}
		
}
