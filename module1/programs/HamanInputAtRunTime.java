package module1.programs;
import java.util.Scanner;

public class HamanInputAtRunTime 
{
	
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		String a=	s1.next();
		System.out.println(a);
		int b=	s1.nextInt();
		float f1=s1.nextFloat();
		double d=s1.nextDouble();
		boolean b1=s1.nextBoolean();
		short e=s1.nextShort();
		long h=s1.nextLong();
		byte j=s1.nextByte();
		
		s1.close();
		
		
	}
}
