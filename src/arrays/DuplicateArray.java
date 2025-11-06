package arrays;

public class DuplicateArray {
	
	    public static void main(String[] args) {
	        int a[] = {2, 3, 4, 56, 56, 4};

	        System.out.print("After removing duplicates: ");
	        for (int i = 0; i < a.length; i++) {
	            int j;
	            for (j = 0; j < i; j++) {
	                if (a[i] == a[j]) {
	                    break;
	                }
	            }
	            if (i == j) {
	                System.out.print(a[i]+" ");
	            }
	        }
	    }
	}

