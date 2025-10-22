package max;

public class SwappingNumber {
	
	public static void main(String[] args) {
		int a=10;
		int b=12;
		System.out.println("Numbers before swapping ==> a , b => "+a+" , "+b);
		System.out.println("Numbers after (no logic) swapping ==> a , b => "+b+" , "+a);
		//Logic-1 By assuming 3rd variable
		int t;
		t=a;
		a=b;
		b=t;
		System.out.println("Numbers after (using 3rd variable) swapping ==> a , b => "+a+" "+b);
		// Logic-1 by addition and substraction 
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("Numbers after (addition, substraction logic) swapping ==> a , b => "+b+" , "+a);
		// Logic-2 by multiplication and division
		a=(a*b)/b;
		b=(a*b)/a; 
		System.out.println("Numbers after (multiplication division logic) swapping ==> a , b => "+b+" , "+a);
		// Logic-3 by bitwise operator
		a=a^b;
		b=a^b;
		a=a^b;
		
		System.out.println("Numbers after (bitwise operator) swapping ==> a , b => "+b+" , "+a);
	// Logic-4 by one line expression
		b=(a+b)-(a=b);
		System.out.println("Numbers after (One line expression) swapping ==> a , b => "+b+" , "+a);
	}

}
