package Basic_Java;

import java.util.HashSet;

public class java3 {
	
	public static void main(String[] args) {
		
		HashSet<Integer> set = new HashSet<Integer>();
		set.add(1);
		set.add(2);
		set.add(3);
		
		for(int i=0;i<set.size();i++) {
			System.out.println(set);
		}
		
	}

}
