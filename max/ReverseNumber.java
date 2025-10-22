package max;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ==> ");
		int num=sc.nextInt();
//		int rev=0;
//		while(num!=0) {
//			rev=rev*10+num%10;
//			num=num/10;
//		}
    	// by using StringBuffer class with String.valueOf method
//		StringBuffer sb=new StringBuffer (String.valueOf(num));
//		StringBuffer rev=sb.reverse();
		
		// by using StringBuffer with append method-
//		StringBuffer sb=new StringBuffer();
//		sb.append(num);
//		sb.reverse();
		
		//by using StringBuilder class with String.valueOf method
//		StringBuilder sbl=new StringBuilder(String.valueOf(num));
//		sbl.reverse();
		
		// by using StringBuilder class with append method
		StringBuilder sbl=new StringBuilder();
		sbl.append(num);
		sbl.reverse();
		System.out.println("Reverse Number ==> "+sbl);
	}

}
