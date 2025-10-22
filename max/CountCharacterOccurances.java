package max;

public class CountCharacterOccurances {
	public static void main(String[] args) {
		String s="i am a java developer from greater noida";
		int total_count=s.length();
		System.out.println("Total character in the string ==>"+total_count);
		s=s.replaceAll("a", "");
		int total_count_withouta=s.length();
		int count=total_count-total_count_withouta ;
		System.out.println("Total a char ==> "+count);
		
	}

}
