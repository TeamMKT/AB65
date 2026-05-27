package module2;
public class MChild2 extends ParentClass
{
	static void addToWishlist()
	{
		System.out.println("Adding Product to wishlist");
	}
	public static void main(String[] args) 
	{
		browserlaunch();
		loginToApplication();
		addToWishlist();
		
	}
}
