package arrays;

public class Ascen {
 public static void main(String[] args) {
	int a[]= {2,3,7,5,6,8};
	int t;
	for (int i = 0; i < a.length; i++) {
		for (int j = i+1; j < a.length; j++) {
			if (a[i]>a[j]) {
				t=a[i];
				a[i]=a[j];
				a[j]=t;
				
				
			}
			
		}
		System.out.println(a[i]);
		
	}
}
}
