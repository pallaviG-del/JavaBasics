package demo;

public class MainClass {
	
	
		//syso---ctrl+spacebar
	public static void main(String[] args) {
		System.out.println("Hello java");
		
		MainClass obj = new MainClass();
		obj.addition();
		obj.subtraction();
		
//		//addition of 2 numbers
//		
//		int a = 10;
//		int b = 20;
//		int c = a+b;
//		System.out.println("a+b="+c);
//		
//		
//		//Subtraction 
//		
//		int p = 40;
//		int q = 20;
//		int r = p-q;
//		System.out.println("p-q="+r);
	}
	
	public void addition() {
		
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println("addition="+ c);
		
	}
	
	public void subtraction() {
		int a= 10;
		int b = 5;
		int c = a-b;
		System.out.println("subtraction="+c);
		
	}

}
