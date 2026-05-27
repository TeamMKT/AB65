package module2;

import java.util.Scanner;

class ParentProgram3
{
	
	void login()
	{
		System.out.println("Login using Email Id");
	}
	
}
public class MethodOveriding3 extends ParentProgram3
{
	void login()
	{
		System.out.println("Login using Mobile No");
	}
	public static void main(String[] args) 
	{
		if(its  a mobile no)
		{
		MethodOveriding3 m1=new MethodOveriding3();
		m1.login();
		}
		else
		{
		ParentProgram3 p1=new ParentProgram3();
		p1.login();
		}
	}
}
