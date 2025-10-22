package max;

import java.util.Scanner;

public class LargestNumThree {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number ==> ");
		int first=sc.nextInt();
		System.out.println("Enter second number ==> ");
		int second=sc.nextInt();
		System.out.println("Enter third number ==> ");
		int third=sc.nextInt();
		// Approach 1
		if (first>second && first>third) {
			System.out.println("first number is the largest number ==> "+first);
		}
		else if(second>first && second>third){
			System.out.println("second number is the largest number ==>"+second);	
		}
		else {
			System.out.println("third number is the largest number ==>"+third);
		}
		
		// Approach 2 by using ternary operator
		
		//int largest=first>second?first:second;
		//System.out.println("largest number is ==> "+largest);
		
		int larges=(first>second?first:second)>third?(first>second?first:second):third;
		System.out.println("largest number is ==> "+larges);
		
	}

}
