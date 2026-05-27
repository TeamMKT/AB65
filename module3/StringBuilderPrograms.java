package module3;
public class StringBuilderPrograms 
{
	public static void main(String[] args) 
	{
		
		StringBuilder s2=new StringBuilder("Automation");
		System.out.println(s2.insert(0, "Selenium "));
		s2.reverse();
		
		s2.replace(0, 0, null);
		s2.substring(0);
		s2.substring(0, 0);
		s2.length();
		s2.capacity();
		s2.delete(0, 0);
		s2.charAt(0);
		
	}
}
