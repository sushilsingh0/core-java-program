package max;

import java.util.Scanner;

public class SwappingNumber1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number a ==> ");
		int a=sc.nextInt();
		System.out.println("Enter number b ==> ");
		int b=sc.nextInt();
		System.out.println("Numbers before swapping a, b ==>"+a+" , "+b);
		
		// by using multiplication and division when both number not equal to zero
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("Numbers after swapping a, b ==>"+a+" , "+b);
		// by using addition and substraction or + & - operator
	//	a=a+b;
	//	b=a-b;
	//	a=a-b;
	//	System.out.println("Numbers after swapping a, b ==>"+a+" , "+b);
		// by using 3rd variable
	//	int t;
	//	t=a;
	//	a=b;
	//	b=t;
	//	System.out.println("Numbers after swapping a, b ==>"+a+" , "+b);
		// No logic Swapping of two Number
	//	System.out.println("Numbers before swapping a, b ==>"+b+" , "+a);
		
	}

}
