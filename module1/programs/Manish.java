package module1.programs;
public class Manish 
{
	static void add()
	{
		System.out.println("Addition");
	}
	void sub()
	{
		System.out.println("Subtraction");
	}
	void mul()
	{
		System.out.println("Multiplication");
	}
	public static void main(String[] args) 
	{
		add();
		Manish m=new Manish();//Syntax of creating an Object
		m.sub();//calling non static method
		m.mul();//calling non static method
	}
}
