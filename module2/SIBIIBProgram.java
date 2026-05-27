package module2;
public class SIBIIBProgram 
{
	SIBIIBProgram()   //constructor
	{
		System.out.println("Constructor 1");
	}
	SIBIIBProgram(int a)   //constructor
	{
		System.out.println("Constructor 2");
	}
	static             //SIB
	{
		System.out.println("SIB");
	
	} 
	{                   //IIB
		System.out.println("IIB");
	}
	public static void main(String[] args) //Main Method
	{
		SIBIIBProgram s1=new SIBIIBProgram();
		SIBIIBProgram s2=new SIBIIBProgram(100);

		System.out.println("Main Method");

	}
}
