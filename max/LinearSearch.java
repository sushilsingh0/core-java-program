package max;

public class LinearSearch {
 
	public static void main(String[] args) {
		int [] x= {1,2,3,4,5,6,7,8};
		int search=5;
		boolean flag=false;
		for(int i=0; i<=x.length-1; i++) {
			if(search==x[i]) {
				System.out.println("Element found ==>"+i+"position.");
				flag=true;
				break;
			}
		}
		if(flag==false) {
			System.out.println("Element not found.");
		}
		
	}
}
