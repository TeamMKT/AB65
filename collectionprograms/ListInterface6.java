package collectionprograms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListInterface6 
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
		
		
		Iterator<String> l2=	l1.iterator();
		while(l2.hasNext())
		{
			System.out.println(l2.next());
		}
		System.out.println("**************************");
		ListIterator<String> l3=	l1.listIterator();
		while(l3.hasNext())
		{
			System.out.println(l3.next());
		}
		System.out.println("**************************");

		while(l3.hasPrevious())
		{
			System.out.println(l3.previous());
		}
	}
}
