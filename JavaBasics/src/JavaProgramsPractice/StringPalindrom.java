package JavaProgramsPractice;

public class StringPalindrom {
	
	public static boolean palindrom(String s) {
		
		s.toLowerCase();
		String rev = "";
		
		for (int i=s.length()-1; i>=0; i--) {
			rev = rev+s.charAt(i);
			
			
		}
	
		return (s.equals(rev));
		
	}

	public static void main(String[] args) {
		String s = "level";
		
		boolean b = palindrom(s);
		
		if(b) {
			
			System.out.println(s +" is palindrom");
		}else {
			System.out.println(s+ " is not palidrom ");
		}
		
		

	}

}
