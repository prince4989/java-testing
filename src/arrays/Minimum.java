package arrays;

public class Minimum {
	public static void main(String[] args) {
		
	
	int a[] = {6,7,2,4,5,3};
	int t;
	
	for(int i=0;i<a.length;i++){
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

