package JavaPrograms;

import java.util.HashMap;

public class programfora2b2c2d4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aabbbbccdddde";
		int count=1;
		HashMap<Character, Integer> map =new HashMap<>();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(!map.containsKey(ch)) {
				map.put(ch, count);
			}
			else
			{
				map.put(ch, map.get(ch)+1);
			}
		}
		for(Character key:map.keySet())
			if(key>1)
			{
				System.out.print(key+""+map.get(key));
			}
		

	}

}
