package JavaProgramsPractice;

public class PrintLeftTraingle {
	
	private static void printLeftTraingle(int k) {
					
			// 8  5*2-2 -2*a          *
			//6   5*2- 2 -2a        *  *
			//4
			//2
			//0
			
			for (int a =0; a<k;a++) {
				
				for(int b=0; b<=2*(k-a)-2; b++) {
					
					System.out.print(" ");
					
					
				}
				
				for(int b=0; b<=a;b++) {
					
					System.out.print("* ");
				}
				
				System.out.println();
			}
		
		
		
			
			
			
	}
	public static void main(String[] args) {
		int i = 6;
		printLeftTraingle(i);
	}

		
	
}
