package module3;
public class StringHowManyAlpha2 
{
	static int countOfALpha=0;
	static int countOfNumeric=0;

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
				if(Character.isDigit(c1[i])==true)
				{
					countOfNumeric++;
				}
		}
	System.out.println("Length of the given String-> "+input.length());
	System.out.println("Count of Total alphabets-> "+countOfALpha);
	System.out.println("Count of Total Numeric-> "+countOfNumeric);

	}
}
