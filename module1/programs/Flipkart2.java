package module1.programs;
public class Flipkart2 
{
	Flipkart2(String un,String pwd)
	{
		System.out.println("4th Cons");
	}
	Flipkart2(String name)
	{
		this("stbymkt@gmail.com","manish123");
		System.out.println("3rd Cons");
	}
	Flipkart2()
	{
		this("https://www.google.com");
		System.out.println("2nd Cons");
	}
	Flipkart2(int a)
	{
		this();
		System.out.println("1st Cons");
	}
	public static void main(String[] args) 
	{
		new Flipkart2(100);
	}
}
