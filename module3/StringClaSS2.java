package module3;

import java.util.Arrays;

public class StringClaSS2 
{
	public static void main(String[] args) 
	{
		String a="school";
		System.out.println(a.indexOf('o'));
		System.out.println(a.lastIndexOf('o'));
		
		String b="My name is Ram";
		String [] s1=	b.split(" ");
		System.out.println(Arrays.toString(s1));
		
		String c="Java,Python,JavaScript,Ruby";
		String [] s2=c.split(",");
		System.out.println(Arrays.toString(s2));
		
		String d="10 March 2026 20 53 46";
		String [] dateformat=d.split(" ");
		System.out.println(Arrays.toString(dateformat));
	}
}
