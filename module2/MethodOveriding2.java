package module2;
class ParentProgram1
{
	void login()
	{
		System.out.println("Login using Email Id");
	}
}
public class MethodOveriding2 extends ParentProgram1
{
	void login()
	{
		System.out.println("Login using Mobile No");
		//super.login();//super.ParentClassMethod();
	}
	public static void main(String[] args) 
	{
		MethodOveriding2 m1=new MethodOveriding2();
		m1.login();
	
	}
}
