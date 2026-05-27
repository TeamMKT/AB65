package collectionprograms;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionProp 
{
	public static void main(String[] args) 
	{
		Collection c1=	new ArrayList();//upcasting
		c1.add(45);
		c1.add("Student");
		c1.add(10.63);
		c1.add(false);
		c1.add('C');
		System.out.println(c1);

		
	}
}
