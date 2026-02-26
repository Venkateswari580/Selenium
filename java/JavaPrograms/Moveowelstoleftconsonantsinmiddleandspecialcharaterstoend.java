package JavaPrograms;

public class Moveowelstoleftconsonantsinmiddleandspecialcharaterstoend {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome@#$RYall#%^&";
		int vowelcount=0;
		int consonantcount=0;
		int specialcharactercount=0;
		String expectedstr="";
		String vowel="";
		String consonants="";
		String specialchar="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
			{
				vowelcount++;
				vowel=vowel+ch;
			}
			else if((ch>='a'&& ch<='z')||(ch>='A'&& ch<='Z'))
			{
				consonantcount++;
				consonants=consonants+ch;
			}
			else
			{
				specialcharactercount++;
				specialchar=specialchar+ch;
			}
		}
		expectedstr=expectedstr+vowel+consonants+specialchar;
		System.out.println(vowelcount);
		System.out.println(consonantcount);
		System.out.println(specialcharactercount);
		System.out.println(expectedstr);

	}

}
