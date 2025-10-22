package max;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadDataFromTextFile {
	public static void main(String[] args) throws IOException {
		//Approach : 1 by using file reader and buffer reader class
//		FileReader fr=new FileReader("C:\\Users\\sushi\\OneDrive\\Desktop\\New Text Document.txt");
//		BufferedReader bf=new BufferedReader(fr);
//		String str="";
//		while((str=bf.readLine())!=null) {
//			System.out.println(str);
//		}
//		bf.close();
	//	Approach : 2 by using file and scanner class
//	File file=new File ("C:\\\\Users\\\\sushi\\\\OneDrive\\\\Desktop\\\\New Text Document.txt"); 
//	Scanner sc=new Scanner(file);
//	while (sc.hasNextLine()) {
//		System.out.println(sc.nextLine());
//	}
		// Approach : 3 by using file, scanner and delimeter => basically we using loop statement
		// for the reading file,here we are using delimeter method for the reading file
		File file = new File ("C:\\Users\\sushi\\OneDrive\\Desktop\\New Text Document.txt");
	Scanner sc=new Scanner(file);	
	sc.useDelimiter("\\z");	
		System.out.println(sc.next());
	}

}
