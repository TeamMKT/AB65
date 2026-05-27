package module2;
class V4
{
	V4()
	{
		System.out.println("Constructor 4");
	}
}
class V3 extends V4
{
	V3()
	{
		System.out.println("Constructor 3");
	}
}
class V2 extends V3
{
	V2()
	{	
		System.out.println("Constructor 2");
	}
}
public class V1 
{
	
	public static void main(String[] args) 
	{
		V2 v1=new V2();

	}
}
