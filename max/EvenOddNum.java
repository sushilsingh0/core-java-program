package max;

import java.util.Scanner;

public class EvenOddNum {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ==> ");
		int a=sc.nextInt();
		int even=0;
		int odd=0;
		while (a!=0) {
			int rem=a%10;
			if(rem%2==0) {
				even++;
			}
				
				else{
					odd++;
					
				}
			a=a/10;
			}
		System.out.println("The Even digit in the number ===> "+even);
		System.out.println("The Odd digit in the number ===> "+odd);
		}
}	
		
	


