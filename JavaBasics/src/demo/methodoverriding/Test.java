package demo.methodoverriding;

	
public class Test {

	static {
		
		System.out.println("Rules of overriding:"
				+ "\n1. return type should be same or co-variant "
				+ "(untill 1.4V return type must be same) "
				+ "\nit is applicable only for object types not for premitives"
				+ "\ne.g: "
				+ "\na. p.return type-Object -- c.return type:String, StringBuffer or Object"
				+ "\nb. p.return type:Number -- c.return type: Number/Interger"
				+ "\nc. p.retun type- String --child return type-Object is INVALID"
				+ "\nd. double to int or vice versa in Invalid. as its premitives "
				+ "\n2. Private method can not be overided. we can define same method in child clss which is child class specific"
				+ "\n3. final methods cant be overided"
				+"\n4.	scope of access modifier cant be reduced "
				+ "\n  private(NA for overiding)-->default->protected->>public "
				+ "\n5. abstract methods should be overrided in child class for their implementation"
				+ " \n and we can define non abstract to abstract method in child class to prevent its further use in next level child classes");
			System.out.println("\n----------------------------------------------------------------------------------------------------------------------"
					+ "\nOUTPUT------>");
			
		
	}
	
	public static void main(String[] args) {
	
		Parent p = new Parent();
		p.m1();  //parent
		p.m2();  //parent
		
		Child c = new Child();
		c.m1();   //child
		c.m2();   //parent as m2 not available in child
		
		
		Parent p1 = new Child();
		p1.m1();    //child
		p1.m2();	//parent as me not redefined in child
					
		p1.m3();	// parent  -- as m3 is static method so it can not be overrided
					//it is method hiding
		p.m3();     //parent
		
		p1.m5();    // child --access modifier changed
		p1.m6();
		System.out.println(p1.m7());
		
		p.m8();
		c.m8();
		p1.m8();
		
//		p.m9();
//		c.m9();
//		p1.m9();
//		p1.m3();

	}

}
