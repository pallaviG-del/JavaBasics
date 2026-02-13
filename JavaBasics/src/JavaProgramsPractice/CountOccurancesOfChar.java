package JavaProgramsPractice;

import java.util.HashMap;
import java.util.Map;

public class CountOccurancesOfChar {

	public static void main(String[] args) {
	
		String s = "Ramyaiipp";
		
		char[] c = s.toCharArray();
		
		Map<Character, Integer> charmap = new HashMap();
		
		for(char ca : s.toCharArray()) {
			
			charmap.put(ca, charmap.getOrDefault(ca, 0)+1);
			
		}
		
		System.out.println("character occurances:");
		
		for(Map.Entry<Character, Integer> entry : charmap.entrySet()) {
			
			System.out.println(entry.getKey() + " "+ entry.getValue());
			
		}
		
		boolean[] b = new boolean[s.length()];
		
		System.out.println("character occurances: ");
		
		for(int i= 0 ; i<s.length();i++) {
			
			if(b[i]) {
				
				
				continue;
			}
				
			
			int count =1;
			
			for(int j=i+1; j<s.length(); j++) {
				
				if(c[i]==c[j]) {
					
					count++;
					b[j]=true;
								
				}
			
			}
			
			System.out.println(c[i]+ " : "+ count);
		}
		
		
		
		
		}
		
		
		

	}


