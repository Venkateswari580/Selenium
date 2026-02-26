package JavaPrograms;

import java.util.HashMap;

public class countcharacteroccurencesinstring {
	public static void getchaaractercount(String name)
	{
		HashMap<Character,Integer> map=new HashMap<>();
		char[] arr=name.toCharArray();
		for(char c:arr)
		{
			if(!String.valueOf(c).isBlank())
			{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c)+1);
			}
			else
			{
				map.put(c, 1);
			}
		}
		}
		System.out.println(name+" "+map);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*String str="welcomemlee";
		int characterlength=str.length()-str.replace("e", "").length();
		System.out.println(characterlength);
	
		
		String str1="tHi$ iS A jAVa pROgramM foR BeGinnERs iN te$TiNg";
				int countoft=str1.length()-str1.replaceAll("t", "").length();
				System.out.println(countoft);*/
		getchaaractercount("tHi$ iS A jAVa pROgramM foR BeGinnERs iN te$TiNg");
				
				
	}

}
