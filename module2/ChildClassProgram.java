package module2;

public class ChildClassProgram extends ParentClassProgram
{
	static void searchingProduct()
	{
		System.out.println("Searching product");
	}
	public static void main(String[] args) 
	{
		login();
		searchingProduct();
		logout();
		
	}
}
