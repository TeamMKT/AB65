package collectionprograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetProperty 
{
	public static void main(String[] args) 
	{
			
		Set s1=	new HashSet();
		s1.add("java");	
		s1.add("ruby");
		s1.add("python");
		s1.add("javascript");
		s1.add("typescipt");
		s1.add("nodejs");
		System.out.println(s1);
		List l1=	new ArrayList(s1);
		System.out.println(l1);
		l1.add("java");
		
		System.out.println(l1);


		
	}
}
