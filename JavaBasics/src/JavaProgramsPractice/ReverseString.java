package JavaProgramsPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
	
		
		ReverseString obj = new ReverseString();
	
		
	String name = "Pallavi";
	System.out.println("reversed String with function:" + obj.reverseString1(name));
	
	/* 1. USING for loop: */
	String s = "";
	char ch;
	
	System.out.println(name.length());
	
	for(int i=0; i<name.length(); i++) {
		
		ch = name.charAt(i);
		
		s= ch+s;
		
		
	}
	
	System.out.println(s);
	
	
	
	/* Using String Builder*/
			
	StringBuilder sb = new StringBuilder();
	sb.append(name);
	sb.reverse();
	System.out.println("String builder sb = " +sb);
	String ss = sb.toString();
	System.out.println("String builder to string ss= " +ss);
	
	
	/* Using String buffer*/
	
	StringBuffer strbfr = new StringBuffer(name);
	
	strbfr.reverse();
	
	System.out.println(strbfr);
	
	
	/* Using Char array*/
	
	char[] arr = name.toCharArray();
	
	for (int i= arr.length-1; i>=0; i--) {
		
		System.out.print(arr[i]);
		
	}
	
	System.out.println("\n");
	
	/* Using collections*/
	
	List<Character> l = new ArrayList<>();
	 for(char c : arr)
		 l.add(c);
	 
	 Collections.reverse(l);
	 
	 ListIterator li = l.listIterator();
	 
	 while(li.hasNext()) {
		 
		Object o = li.next();
		
		 System.out.print(li.next());
	 }
	 
	  
	
	  	//using user input (Scanner)
		 String s1 = "";
		 char ch1;
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("enter string : " );
		  
		 
		 if(sc.hasNext()) {
			 
			 String str = sc.nextLine();
			 
			 for(int i = 0; i<str.length(); i++) {
				 
			ch1 = str.charAt(i);
			s1= ch1+s1;
			
						 
			 }
			 System.out.println(s1);
			 
		 }else {
			 
			 System.out.println("no i/p provided");
		 }
		 
		 sc.close();
				
	   
	
	
	
	
	}
	
	public String reverseString1(String name) {
		
		//String reversedname = name;
		String r= " ";
		char c;
		
		int namesize = name.length();
		System.out.println(namesize);
		for (int i = 0; i<namesize; i++) 
		{
			
			c= name.charAt(i);
			r= c+r;
			
		}
		
		return r;
	}
	
	

}
