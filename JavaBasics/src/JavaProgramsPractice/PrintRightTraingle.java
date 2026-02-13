package JavaProgramsPractice;

public class PrintRightTraingle {

	public static void main(String[] args) {
		
		int n =5;
		
		PrintRighttraingle(n);
	}

	private static void PrintRighttraingle(int n) {
		
		int a,b;
		
		for(a=0; a<n; a++) {
			
			for(b=0; b<=a; b++) {
				
				
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
	}

}
