package module1.programs;
public class AdditionProgramOne2 
{
	static void add(int a,int b)    //local variable
	{
		int c=a+b;//local variable
		System.out.println(c);
	}
	static void add(char a)    //local variable
	{
		System.out.println("method 1");
	}
	static void add(String a)    //local variable
	{
		System.out.println("method 2");
	}
	static void add(String a,String b)    //local variable
	{
		System.out.println("method 3");
	}
	static void add(String a,String b,int c,boolean d)    //local variable
	{
		System.out.println("method 3");
	}
	public static void main(String[] args) 
	{
		AdditionProgramOne2 a1=new AdditionProgramOne2();
	
		add(3,5);
		add('X');
	//	add("Address");
		add("Ram","House no 16",9,true);
		add("Ram","Ram");
		
	}
}
