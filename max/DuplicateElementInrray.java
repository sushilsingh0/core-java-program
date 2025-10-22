package max;

import java.util.HashSet;

public class DuplicateElementInrray {
	public static void main(String[] args) {
		int [] x= {1,2,3,4,5,6,7,8,9,8,7,6};
//		boolean flag=false;
//		for (int i=0; i<x.length; i++) {
//			for (int j=i+1; j<x.length; j++) {
//				if(x[i]==x[j]) {
//					System.out.println("Element found Duplicate  ==> "+x[i]+".The "+i+"th element is the duplicate.");
//					flag=true;
//				}
//			}
//			
//		}
//		if(flag==false) {
//			System.out.println("Element not found");
//		}
		boolean st=false;
	HashSet<Integer> hs=new HashSet<>();
	for(int i:x) {
		if(hs.add(i)==false) {
			System.out.println("Duplicate element found ==>"+i);
			st=true;
		}
	}
	if(st==false) {
		System.out.println("No any duplicate element found");
	}
//	System.out.println(hs.add(1));this is replace by the simple for loop.
//	System.out.println(hs.add(2));
//	System.out.println(hs.add(3));
//	System.out.println(hs.add(4));
//	System.out.println(hs.add(5));
//	System.out.println(hs.add(6));
//	System.out.println(hs.add(7));
//	System.out.println(hs.add(8));
//	System.out.println(hs.add(9));
//	System.out.println(hs.add(8));
//	System.out.println(hs.add(7));
//	System.out.println(hs.add(6));
	
	
	
	
	}
	}
