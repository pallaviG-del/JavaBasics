package JavaProgramsPractice;

public class ReverseNumberUsingWhileLoop {

	
	static int reverse(int i) {
		
		int rev = 0;
		int rem;
		
		while(i>0) {
			
			rem= i%10;
			
			rev = (rev*10)+rem;
			
			i= i/10;
		}
		
		
		return rev;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int i= 273;
		
		System.out.println("reverse number i="+ reverse(i));

	}

}
