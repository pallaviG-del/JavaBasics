package demo.InstanceBlockPractice;

public class Instance1 {
	
	static {
		
		System.out.println("Instance block"
				+ "\n1. Instance block is executed only if we created object of the class"
				+ "\n without object it wont execute only main method gets executed"
				+ "\n2. execution of program- it checks for static block and executes staic control flow 1st"
				+ "\n  then executes  main method  and instance flow and contructor if object is created"
				+ "\n3. instance control flow is executed each time object is created "
				+ "\n4. for child class- it starts with parent instance block and child instance block and child main method"
				+ "		\n  even if patrnt object is not created in parent class it executes parent instance block. "
				+ "\n  it doesnt execute parent main method ");
	}
	
	
	
	int i=0;
	
	{
		
	System.out.println("1st instance block-onstance1");
	}

	public static void main(String[] args) {
		
		System.out.println("main");
		//Instance1 instance1  = new Instance1();
	

	}
		

	{
		
	System.out.println("2nd instance block-instance1");
	
	
			}

}
