package max;

public class ReverseEachWordinaString { 
	public static void main(String[] args) {
		String s="hello i am java developer from greater noida";
		String [] sch=s.split(" ");
		String reverseStr="";
		
		for(String w:sch) {
			String reversewords="";
			//Approach-1
//			for(int i=w.length()-1; i>=0; i--) {
//				reversewords=reversewords+w.charAt(i);
//			}
//			reverseStr=reverseStr+reversewords+" ";
//			
//		}
//		System.out.println(reverseStr);
		//Approach -2
		StringBuilder sbl=new StringBuilder(w);
		sbl.reverse();
		reverseStr=reverseStr+sbl.toString()+" ";
	}
System.out.println(reverseStr);
}}
