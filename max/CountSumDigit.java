package max;

import java.util.Scanner;

public class CountSumDigit {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number  ==> ");
		int a=sc.nextInt();
		int sum=0;
		while(a!=0) {
			sum=sum+a%10;
			a=a/10;
		}
		System.out.println("Sum of Digits ==> "+sum);
	}

}
