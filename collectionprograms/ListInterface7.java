package collectionprograms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListInterface7 
{
	public static void main(String[] args) 
	{
			
		List<String> l1=new ArrayList<String>();//upcasting
		l1.add("Java");
		l1.add("Python");
		l1.add("JavaScript");
		l1.add("TypeScript");
		l1.add("Ruby");
		System.out.println(l1);
		
		l1.get(0);
		
	l1.indexOf(l1);
		
		
	}
}
