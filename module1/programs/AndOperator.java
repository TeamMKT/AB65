package module1.programs;
public class AndOperator 
{
	public static void main(String[] args) 
	{
		int a=10;//local
		int b=20; ;//local
		int c=30; //local
	//(a+b*c(d/10))
		if(a>10 && b==20)//false ,true
		{
			System.out.println("case 1");//false
		}
		if(a>10 || b==20)//false,true
		{
			System.out.println("case 2");//true
		}
		if(!(a>10 && b==20))//false,true->false->TRUE
		{
			System.out.println("case 3");//true
		}
		if(!(a>10 || b>=20))//false,true->true->false
		{
			System.out.println("case 4");//false
		}
		if((a!=b || b==20) || c==90)
		{
			System.out.println("case 5");
		}
		
		
		
	}
}
