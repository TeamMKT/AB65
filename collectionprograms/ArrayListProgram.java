package collectionprograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

public class ArrayListProgram 
{
	public static void main(String[] args) 
	{
		Set<String> s1=	Collections.singleton("Student1");
		System.out.println(s1);
		s1.add("Stduent 2");
		
		
		ArrayList a1=new ArrayList();
		a1.add(80);
		a1.add(90);
		a1.add(70);
		a1.add(75);
		a1.add(98);
		a1.add(90);
		System.out.println(a1);
		
	//	System.out.println(Collections.max(a1));
	//	System.out.println(Collections.min(a1));
	//		Collections.sort(a1);
	//		System.out.println(a1);
	//		Collections.reverse(a1);
	//		System.out.println(a1);
		System.out.println(Collections.binarySearch(a1, 75));

	//	System.out.println(Collections.frequency(a1, 90));

		
		
	}
}
