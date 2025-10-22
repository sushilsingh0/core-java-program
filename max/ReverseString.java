package max;

public class ReverseString {
	public static void main(String[] args) {
		String str="abcde";
		String revstr="";
		// by using string concataion method
	//	for (int i=str.length()-1; i>=0; i--) {
	//		revstr=revstr+str.charAt(i);
	//	}
	//	System.out.println("Reverse String ==>"+revstr);
	// String conversion toCharArray
	//	char ch[]=str.toCharArray() ;
	// for(int i=ch.length-1; i>=0; i--) {
	//	revstr=revstr+ch[i];
	// }
	// System.out.println("Reverse String ==>"+revstr);
		// by using StringBuffer
	//	StringBuffer sbr=new StringBuffer(str);
	//	sbr.reverse();
	//	System.out.println("Reverse String ==> "+sbr);
		// by using StringBuilder
		StringBuilder sbl= new StringBuilder(str) ;
		sbl.reverse();
		System.out.println("Reverse String ==> "+sbl);
	}

}
