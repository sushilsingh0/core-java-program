package max;
// 

import java.util.Scanner;

public class FactorialNu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Integer number ==> ");
		int n=sc.nextInt();
		int fact=1;
		for(int i=1; i<=n;i++) {
			fact=fact*i;
		}
		System.out.println(fact);
	}

}
