package module3;

public class ThrowinganException 
{
	public static void main(String[] args) 
	{
		if(2==1)
		{
		throw new NullPointerException("Cell is empty");
		}
		else
		{
		throw new ArithmeticException("File location is wrong");
		}
	}
}
