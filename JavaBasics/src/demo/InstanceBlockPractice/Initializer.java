package demo.InstanceBlockPractice;

public class Initializer {
	
	private static String m1(String msg) {
		
		System.out.println("m1" +"--" + msg);
		return msg;
	}
	
	static String s= m1("5");
	
	static {
		
		System.out.println(s);
	
	}
	
	public Initializer()
	{
		m=m1("1");
	}

	public static void main(String[] args) {
		Object o= new Initializer();

	}
	
	{
		
		m= m1("2");
	}
	String m= m1("3");
	{
		
		System.out.println(m);
	}
	
	
}
