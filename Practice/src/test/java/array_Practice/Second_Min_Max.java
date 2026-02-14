package array_Practice;

public class Second_Min_Max {
	
	public static void main(String[] args) {
		
		int[] a = {100,300,200,100,400};
		int max =Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]>max) {
				smax=max;
				max=a[i];
			}else if(a[i]>smax && a[i]!=max) {
				smax=a[i];
			}
			
		}
		System.out.println(smax);
	}

}
