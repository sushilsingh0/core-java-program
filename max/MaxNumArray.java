package max;

public class MaxNumArray {
	public static void main(String[] args) {
		int [] x= {1,2,3,4,4,5,6,6,7,8,9,12};
		int max=x[0];
		for(int i=1; i<x.length; i++) {
			if(max<x[i]) {
				max=x[i];
			}
		}
		System.out.println("The Max number present in the element ==>"+max);
		}
}
