package module3;
public class StringOnlyConsitOfAlphabet 
{
	static int countOfALpha=0;
	
	public static void main(String[] args) 
	{
		String input="k v no 2 bangalore";
		char [] c1=	input.toCharArray();
		
		for(int i=0;i<input.length();i++) 
		{
		boolean b1=	Character.isAlphabetic(c1[i]);
			if(b1==true)
			{
				countOfALpha++;
			}
		
		}
	System.out.println(countOfALpha);
	if(countOfALpha==input.length())
	{
		System.out.println("String consist of only alphabets");
	}
	else
	{
		System.out.println("NOt just alphabet");

	}
	}
}
