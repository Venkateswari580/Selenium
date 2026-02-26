package JavaPrograms;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class readdatafromtextfile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		/*FileReader fr=new FileReader("E:\\VenkyPractice\\Selenium.txt");
		BufferedReader br=new BufferedReader(fr);
		String str;
		while((str=br.readLine())!=null)
		{
			System.out.println(str);
		}
		*/
		
		File file=new File("E:\\VenkyPractice\\Selenium.txt");
		Scanner sc=new Scanner(file);
		while(sc.hasNextLine())
		{
			System.out.println(sc.nextLine());
		}
		FileWriter fw=new FileWriter("E:\\VenkyPractice\\Selenium.txt");
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("Selenium with java");
		bw.write("Selenium with C");
		bw.write("Selenium with C#");
		System.out.println("Finished!!!");
		bw.close();

	}

}
