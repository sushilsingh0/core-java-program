package max;
//Array having no duplicates.
//Array should be in range.
//Array not need to be sorted.

public class MissingNumberArray {
	public static void main(String[] args) {
		int [] x= {1,2,4,5,6};
		int sum1=0;
		int sum2=0;
		for (int i=0; i<x.length;i++) {
			sum1=sum1+x[i];
		}
		System.out.println("Sum of all the element in the array ==> "+sum1);
		for(int i=1; i<=6; i++) {
			sum2=sum2+i;
		}
		System.out.println("Sum of all the range element in the array ==> "+sum2);
		System.out.println("Missing number in the Array ==>" +(sum2-sum1));
	}

}
