package demo.InstanceBlockPractice;

public class Instance2 extends Instance1 {

	{
		
		System.out.println("1st instance block-Instance2");
	}
	
	public Instance2(){
		
		System.out.println("Instance2 constructor");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main");
	Instance2 instance2 = new Instance2();
		Instance1 ii = new Instance2();
		
	}

	
	{
		
		System.out.println("2nd instance block-Instance2");
	}
}
