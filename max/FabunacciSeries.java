package max;

import java.util.Scanner;

public class FabunacciSeries {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the length of the fabunacci Series ==> ");
		int n=sc.nextInt();
		int a=0;
		int b=1;
		int sum=0;
		System.out.print(a+" ,"+b);
		
		for (int i=2; i<=n;i++) {
			sum=a+b;
			System.out.print(     " ,"+sum);
			a=b;
			b=sum;
			
		}
		
	}

}
