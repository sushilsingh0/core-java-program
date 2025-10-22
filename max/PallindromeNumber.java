package max;

import java.util.Scanner;

public class PallindromeNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number ==> ");
		int a=sc.nextInt();
		int org=a;
		int r=0;
		
		while (a!=0) {
			 r=r*10+a%10;
			a=a/10;
		}
		System.out.println("The reverse number ==> "+r);
		if (org==r) {
			System.out.println("Number is Pallindrome Number");
		}
		else 
			System.out.println("Number is not a Pallindrome Number");
		
		
	}

}
