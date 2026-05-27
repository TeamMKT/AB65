package module1.programs;
public class Globalvariable2 
{
	static int a=100;     //global 
	int b=8525;     //global 

	public static void main(String[] args) 
	{
			System.out.println(a);
			Globalvariable2 g1=new Globalvariable2();
			System.out.println(g1.b);
			
	}
}
