package collectionprograms;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorClass2 
{
	public static void main(String[] args) 
	{
		
		Vector<String> v1=new Vector<String>();
		//Note: element,elements
		v1.add("Java");
		v1.add("Ruby");
		v1.add("Javascript");
		v1.add("Python");
		v1.add("C");

		System.out.println(v1);
		
		
		//Enumeration
		Enumeration<String>	e1	=	v1.elements();
			//nextElement-Object   //hasMoreElements->boolean
		System.out.println("Forward Iteration using Enumeration:");
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
		
		Iterator<String> i2=				v1.iterator();
		System.out.println("Forward Iteration using Iterator:");
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		
		ListIterator<String> i3=					v1.listIterator();
		System.out.println("Forward Iteration using listIterator:");

		while(i3.hasNext())
		{
			System.out.println(i3.next());
		}
		System.out.println("Backword Iteration using listIterator:");

		while(i3.hasPrevious())
		{
			System.out.println(i3.previous());
		}
		
	}
}
