package JavaPrograms;

import java.util.Arrays;

public class Fetchalphatesfromstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="37&*$%fauQosb)shsiAB";
		String str1=str.replaceAll("[^A-Za-z]", "");
		System.out.println(str1);
			char chararray[]=str1.toCharArray();
			Arrays.sort(chararray);
			System.out.println(chararray);
			
		}

	}


