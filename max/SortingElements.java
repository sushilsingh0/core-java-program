package max;

import java.util.Arrays;
import java.util.Collections;

public class SortingElements {
	public static void main(String[] args) {
		int [] a= {11,222,33,4,7,5};
		// Aproach 1
		System.out.println("Array before sorting ==> "+Arrays.toString(a));
		Arrays.parallelSort(a);
		System.out.println("Array after sorting ==> "+Arrays.toString(a));
		// Aproach 2
		Arrays.sort(a);
		System.out.println("Array after sorting ==> "+Arrays.toString(a));
		// Aproach 3 
		Integer [] q= {12,2,3,4,45,6,67,7};
		Arrays.sort(q, Collections.reverseOrder());
		System.out.println("Array after sorting ==> "+Arrays.toString(a));
		
	}

}
