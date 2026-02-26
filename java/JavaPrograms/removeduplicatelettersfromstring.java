package JavaPrograms;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class removeduplicatelettersfromstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello world";
		HashSet<Character> set=new LinkedHashSet<>();
		for(char object:str.toCharArray())
		{
			set.add(object);
		}
		for(char removeduplicatestring:set)
		{
			System.out.print(removeduplicatestring);
		}
	}

}
