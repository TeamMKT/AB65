package module2;
public class MChild1 extends ParentClass
{
	static void addTocart()
	{
		System.out.println("Adding Product to Cart");
	}
	public static void main(String[] args) 
	{
		browserlaunch();
		loginToApplication();
		addTocart();
	}
}
