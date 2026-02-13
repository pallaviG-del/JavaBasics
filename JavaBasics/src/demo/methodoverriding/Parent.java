package demo.methodoverriding;

public class Parent {
	
	
	public void m1() {
		System.out.println("parent m1");
		
	}
	
	public void m2() {
		System.out.println("parent m2");
		
		}
	
	public static void m3() {
		
		System.out.println("parent m3");
	}
	
	protected void m5() {
		
		System.out.println("parent m5");
		
	}
	
	
	
	 public final void m6() {
		 
		 System.out.println("parent m6"); // cnt overid final method in child class
	 } 
	 
	
	 public Object m7() {
			
			System.out.println("parent m7");
			return  new Parent();
					
		}
	 
	 public String m8() {
			
			System.out.println("parent m8");
			return  "Parent m8 with return type String";
					
		}
	
	 private void m9() {
			
			System.out.println("parent m9");
		}
	 
	 
	
}
