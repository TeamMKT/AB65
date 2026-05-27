package module1.programs;
public class NonStaticVariable 
{
	static int a=10;
	double b=3.5;
	public static void main(String[] args) 
	{
		a=25;//updated the value fo a
		System.out.println(a);
		NonStaticVariable n1=new NonStaticVariable();
		System.out.println(n1.b=5.9);
		
		
		
	}
}
