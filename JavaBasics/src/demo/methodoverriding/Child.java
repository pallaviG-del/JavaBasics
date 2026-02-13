package demo.methodoverriding;

public class Child extends Parent {

	
		
	
	public void m1() {
		
		
		System.out.println("child m1");
	}
	
	
	public static void m3() {
		
		System.out.println("child m3");
	}
	
	public  void m4() {
		
		System.out.println("child m4");
	}
	
	public void m5() {
		
		System.out.println("child m5");
		
	}
	
	 public String m7() {
			
			System.out.println("Child m7");
			return  "Pallavi";
					
		}
	 
	 public String m8() {
			
			System.out.println("Child m8");
			return  "Parent m8 with return type String";
					
		}
	 
	 private void m9() {
			
			System.out.println("child m9");
		}
}
