package String_Practice;

import java.util.LinkedHashSet;

public class remove_duplicate {
	
	public static void main(String[] args) {
		 String s ="helloe";
	        LinkedHashSet set = new LinkedHashSet();
	        for(int i=0;i<s.length();i++){
	            set.add(s.charAt(i));
	        }
	        
	        
	        
	        System.out.println("Try programiz.pro"+set);
	}

}
