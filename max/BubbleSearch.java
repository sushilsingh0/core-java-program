package max;

import java.util.Arrays;

public class BubbleSearch {
	public static void main(String[] args) {
		int [] a= {4,3,123,5,2};
		System.out.println("Array before sorting ==> "+Arrays.toString(a));
		int n=a.length;
		for(int i=0; i<n-1; i++) {     // iteration for the passes
			for (int j=0; j<n-1; j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
				
			}
			
		}
		System.out.println("Array after sorting ==> "+Arrays.toString(a));
		
	}

}
