package max;
// number not required in sorted

public class MinNumInArray {
	public static void main(String[] args) {
		int [] x= {1,2,3,4,5,6,7,8,9};
		int min=x[0];
		for (int i=1; i<x.length;i++) {
			if(x[i]<min) {
				min=x[i];
			}
		}
		System.out.println("The Minimum number present in the array ==> "+min);
	}

}
