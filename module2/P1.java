package module2;
class P3 
{
	 void add()
	{
		System.out.println("Addition");
	}
}
class P2 extends P3
{
	 void mul()
	{
			System.out.println("multiplication");
	}
	
}
public class P1 extends P2
{
	 void sub()
	{
			System.out.println("Subtraction");
	}
	
	public static void main(String[] args) 
	{
		P1 p1=new P1();
		p1.sub();
		
		p1.add();
		p1.mul();
	
		
	}
}
