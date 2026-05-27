package module1.programs;
class Moon
{
	Moon(char a)
	{
		System.out.println("3rd Cons");
	}
	Moon()
	{
		this('X');
		System.out.println("4th Cons");
	}
}
public class Flipkart3 extends Moon
{
	
	Flipkart3()
	{
		super();
		System.out.println("2nd Cons");
	}
	Flipkart3(int a)
	{
		this();
		System.out.println("1st Cons");
	}
	public static void main(String[] args) 
	{
		new Flipkart3(100);
	}
}
