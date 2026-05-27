package module1.programs;
public class Automation 
{
/*	static void mul(String a,int b,char c)
	{
		System.out.println(c);
		System.out.println("Multiplication");
	}
*/	
	 void add(int a,int b)
	{
		int sum=a+b;
		System.out.println(sum);
	}
	 void sub(int a,int b)
	{
		int c=a-b;
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
	//	mul("Manish",9,'X');
		Automation a1=new Automation();
		a1.add(0,0);
		a1.sub(900,100);
	}
}
