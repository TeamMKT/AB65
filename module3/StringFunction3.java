package module3;
public class StringFunction3 
{
	
	public static void main(String[] args) 
	{
		String a="Java";//String Pool Area-Strings are immutable
		String b="Java";//String Pool Area
		String c="Java";//String Pool Area

		boolean b1=	a.equals(b);
		System.out.println(b1);
		
		
		System.out.println(a==b);
		
		String d=new String("Java");//Heap Memory
		
		boolean b2=	a.equals(d);
		System.out.println(b2);
		
		System.out.println(a==d);
		
		
	}
}
