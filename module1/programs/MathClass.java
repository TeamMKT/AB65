package module1.programs;
public class MathClass 
{
	public static void main(String[] args) 
	{
		double r=	Math.random();
		double	area=	Math.PI*r*r;
		System.out.println(area);
		
		int sum=	Math.addExact(77, 98);
		System.out.println(sum);
		}
}
