package module1.programs;
public class AreaofCircle 
{
	final  static double pi=3.14;
	public static void main(String[] args) 
	{
		
		final int r=10;
		//r=100; you cannot update the value of final variable
		double area=	pi*r*r;
		
		System.out.println(area);
		
	}
}
