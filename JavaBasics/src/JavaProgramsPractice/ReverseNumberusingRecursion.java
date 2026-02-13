package JavaProgramsPractice;

public class ReverseNumberusingRecursion {
	
	static int rev;
	
	static void reverse(int n) {
		
		if(n<=0) 
			return;
		
		
		int rem = n%10;
		rev= (rev*10)+rem; /// 
		
		reverse(n/10);
		
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i = 10;
		
		reverse(i);
		
		System.out.println(rev);

	}

}
