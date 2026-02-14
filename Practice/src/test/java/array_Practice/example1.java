package array_Practice;

public class example1 {
	
	public static void main(String[] args) {
		
		int[] a = {1,2,3,4,1};//declare & intialize 
		System.out.println(a);//internally tostring() implemented return string in hexa decimal form 
		System.out.println(a[0]);
		
		//or---we can override in array .
		
		int[] b = new int[3];
		b[0]=1;
		b[1]=2;
		b[2]=3;
		//System.out.println(b[3]);//array out of bond exception
		System.out.println(b.length);//length is a variable 
		
		char[] c = {'a','b','c'};
		String[] s = {"hello","bye","hi"};
		System.out.println(s[0].length());
	}

}
