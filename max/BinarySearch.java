package max;

import java.util.Arrays;

// in the binary search always element is in the sorted order.

// key is your searchable elements.

// lower value must be less or equal to the higher value.if lower value is greater than the higher
// value then it means there is no any searchable elements so thats why array is always in the 
// sorted order.

// Basically binary search algorithm we need to find the mid value.
public class BinarySearch {
	public static void main(String[] args) {
		int x []= {1,2,3,4,5,6,7,8,9,10};
		boolean flag=false;
		int key=101;
		int l=0;
		int h=x.length-1;
		//int mid =(l+h)/2; yha na likho
		while(l<=h) {
			int mid =(l+h)/2;
			if(x[mid]==key) {
				System.out.println("Element found..");
				flag=true;
				break;
			}
			if(x[mid]<key) {
				l=mid+1;
			}
			if (x[mid]>key) {
				h=mid-1;
			}
			
			
		}
		if(flag==false) {
			System.out.println("Element NOT found..");
		}
				
		// approach using the binarysearch method inbuilt in the Arrays class.
		 System.out.println(Arrays.binarySearch(x, 6));
	}

}
