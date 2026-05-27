package module3;

public class ArithmaticProgram 
{
	public static void main(String[] args) 
	{
		Math.abs(0)
	try {
		int a=1/0;
		System.out.println(a);
		}
	catch(ArithmeticException a1)
	{
		System.out.println("Exception Handling");
	}
	finally
	{
		System.out.println("I will alwasys execute");
	}
	}
}
