package demo;

public class StaticBlockPractice {
	
	  static int b=20;
	  
	  static {
		  
		  System.out.println("about static block: \n1. static block without main method was valid until 1.6V.\n"+		  	   
				  			 "2. from 1.7V main method is compulsory");
		  
	  }
	static {
		
		System.out.println("\nstatic block 1");
		m1();  					
								/* it is indirect read of static var i 
								 from calling static method m1 from static block*/
	
		// System.out.println(i);
								/* --CE-- illegal forward reference.
								(cnt reference a field before it is defined.) 
								it is direct read of static variable from static block */
		
		System.out.println("static block1 --- value of b==" + b); 
								//direct read of static var. its already defined
			
		
	}
	
	static int i;
	
	
	public static void main(String args[]) {
		
		System.out.println("main method");
		StaticBlockPractice s = new StaticBlockPractice();
		m1();
		s.m2();
		System.out.println("value of a in main=" + s.a);
		//i=10;
	}
	
	public static void m1() {
		
		//System.out.println("value of a=" + a);
		
		System.out.println("m1.i =" + i);
	//	i=10;    // static var can be initilized within static block or static method/main method 
	}
	
	public  void m2() {
		
		//System.out.println("value of a=" + a);
		System.out.println("m2.i =" + i); //  static var can be called from non static method
	}
	
		
	static {
		
		System.out.println("static block 2");
		System.out.println("static block 2 --value of i=" +i);
		i=10;                               // static var can be initilized within static block
	}
	
	int a=10;
	


	//static int a ;
}
