package JavaProgramsPractice;

public class CountUpparnLowercase {

	public static void main(String[] args) {
		String s = "paRaMa!@#123";
				
			int uppercase=0;
			int lowercase=0;
			int specialch =0;
			int i =0;
			
			char[] ch = s.toCharArray();
			
			for(char chh : ch) {
			if(ch[i]>='A' && ch[i]<='Z') {
				
				uppercase++;
			}else if(ch[i]>='a' && ch[i]<= 'z'){
				
				lowercase++;
			}else if(chh>='0' && chh<='9') {
				
				i++;
			}else {
				
				specialch++;
			}
			
		
			
	}
			
			System.out.println("uppercase =" + uppercase + "\n" + "lower case =" + lowercase + "\n" + "numbers =" + i +
					"\n" +"special char ="+ specialch );
				
			
			
	}

}
