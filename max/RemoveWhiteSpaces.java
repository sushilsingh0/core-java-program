package max;

public class RemoveWhiteSpaces { 
	public static void main(String[] args) {
		String s="    sushil    singh      ";
		System.out.println("Before removing whitespaces string ==>"+s);
		s=s.replaceAll("\\s", "");
		System.out.println("After removing whitespaces string ==>"+s);
	}

}
