package module1.programs;
public class Globalvariable 
{
	static int a=100;     //global 
	static int b=100;     //global 

	 double pi=3.14; //global-instance variable
	static void add()
	{
		int sum=a+b;
		System.out.println(sum);
	}
	static void sub()
	{
		int c=a-b;
		System.out.println(c);
	}
	static void mul()
	{
		int c=a*b;
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
			mul();
			sub();
			add();
	}
}
