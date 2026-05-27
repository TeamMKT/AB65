package module3;
public class StringFunction2 
{
	
	public static void main(String[] args) 
	{
		String a="Java";//String Pool Area
		String a1=new String("Java");//heap memory
		int []a2=new int[4];//heap momory
		
		StringFunction2 s1=new StringFunction2();//heap momory
		
		boolean b1=		a.equals(a1);
		System.out.println(b1);
	}
}
