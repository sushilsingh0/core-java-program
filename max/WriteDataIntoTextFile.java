package max;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteDataIntoTextFile {
	public static void main(String[] args) throws IOException {
		FileWriter fw=new FileWriter("C:\\Users\\sushi\\OneDrive\\Desktop\\New Text Document.txt"); 
	BufferedWriter bw=new BufferedWriter(fw);
	bw.write("hi i am sushil singh00");
	bw.write("prithy party nahi deti hai");
	System.out.println("writing finished");
	}

}
