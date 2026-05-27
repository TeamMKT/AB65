package module2;
class ParentProgram
{
	void login()
	{
		System.out.println("Login using Email Id");
	}
}
public class MethodOveriding extends ParentProgram
{
	void login()
	{
		System.out.println("Login using Mobile No");
		super.login();//super.ParentClassMethod();

	}
	public static void main(String[] args) 
	{
		MethodOveriding m1=new MethodOveriding();
		m1.login();
	
	}
}
