package module2;
abstract class One          //abstract class
{
	abstract void method1();//abstarct method
}
public class ConcreteClass extends One
{
	public static void main(String[] args) 
	{
		
	}

	void method1() 
	{
		System.out.println("This is what i am going to hide from customer-Real logic");
	}
}
