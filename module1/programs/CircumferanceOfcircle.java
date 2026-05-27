package module1.programs;

import java.util.Scanner;

public class CircumferanceOfcircle 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the value of R:");
		double r=	s1.nextDouble();
		double circumferance=2*Math.PI*r;
		System.out.println("CIrcumferace is:");
		System.out.println(circumferance);
		
		s1.close();
		
		
	}
}
