package demo;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloading mo = new MethodOverloading();
		
		//mo.m1(null); --- give error for abeguity as null is object type so method 
						//argument should be Object/String / Stringbuffer type.
						// here both string n String buffer is available so getting error for ambiguity
	
		mo.m2(10, 10f);
		mo.m2(10f, 10);
	//	mo.m2(10, 10); // error for ambiguity
		
		mo.m3('a'); // we are passing character which is auto promoted to integer and char value is converted to int
		
		///byte--short--int--long--float--double
		///char---int--long.....
	
	}
	
	public void m1(String s) {
		
		System.out.println("string");
	}
	
	public void m1(StringBuffer sb)
	{
		System.out.println("sb");
		
	}
	
	public void m2(int i, float f)
	{
		System.out.println("m2 int float");
		
	}
	
	public void m2( float f, int i)
	{
		System.out.println("m2  float int");
		
	}
	
	public void m3( int i)
	{
		System.out.println("m3   int" + " " + i);
		
	}
}
