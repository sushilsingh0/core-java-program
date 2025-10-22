package max;

import java.util.Scanner;
// number must be greater than 1
// number only must be divided by 1 and number itself
public class PrimeNu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ==> ");
		int a=sc.nextInt();
		int count=0;
		if(a>1) {
			for (int i=1; i<=a; i++) {
				if(a%i==0) {
					 count++;
				}}
					 if(count==2) { 
						 System.out.println("Number is a prime number ==>"+a); 
					 }
				else {
					System.out.println("Number is not a prime number ==>"+a);
				}
						
			}
		
		}
}
