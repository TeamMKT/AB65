package module1.programs;
public class School2 
{
	School2() //constructor
	{
		System.out.println("This is Constrcutor");
	}
	static void add()
	{
		System.out.println("Addition");
	}
	void sub()
	{
		System.out.println("Multiplication");
	}
	public static void main(String[] args) 
	{
		
		School2 s1=new School2();//creating an Object
		add();
		s1.sub();
		School2 s2=new School2();//creating an Object
		s2.sub();
	}
}
