package collectionprograms;

import java.util.HashSet;
import java.util.Set;

public class SetProperty2 
{
	public static void main(String[] args) 
	{
			
		Set<String> s1=	new HashSet<String>();
		s1.add("java");	//7854985
		s1.add("java");	//7854985
		s1.add("ruby");
		s1.add("javascript");
		s1.add("typescript");
		s1.add("python");
		s1.add(null);
		System.out.println(s1);


		
	}
}
