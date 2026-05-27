package module3;
import java.lang.String;
import java.lang.StringBuffer;
import java.lang.StringBuilder;

public class StringFunction4 
{
	
	public static void main(String[] args) 
	{
		String a="Automation";//String Pool Area-Strings are immutable
			a.concat("Testing");
			System.out.println(a);
			
			
		StringBuffer s1=new StringBuffer("Java");//mutable and Heap memory
		s1.append("Selenium");
		System.out.println(s1);
		
		StringBuilder s2=new StringBuilder("Python");
		s2.append("Selenium");
		System.out.println(s2);
		
		
	}
}
