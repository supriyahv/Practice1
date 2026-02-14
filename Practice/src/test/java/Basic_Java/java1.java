package Basic_Java;

import java.util.Scanner;

public class java1 {
	
	public static void main(String[] args) {
		
		int[] a = {1,2,3};
		int[] b = new int[3];
		b[0]=20;
		b[1]=30;
		b[2]=50;
		System.out.println(b[0]);
		System.out.println(a[0]);
		
		for(int i=0;i<3;i++) {
			System.out.println(b[i]);
		}
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter data");
		int input = s.nextInt();
		System.out.println(input);
	}

}
