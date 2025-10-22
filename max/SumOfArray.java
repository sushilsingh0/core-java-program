package max;

public class SumOfArray {
	public static void main(String[] args) {
		int [] x= {1,2,3,4,5,6,7,8};
		int sum=0;
		for(int i=0; i<=x.length-1; i++) {
			//sum=sum+x[i];
		}
		System.out.println(sum);
		//enhanced for loop or foreach loop
		for (int value:x) {
			sum=sum+value;
		}
		System.out.println(sum);
	}

}
