package collectionprograms;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
public class CollectionProp3 
{
	public static void main(String[] args) 
	{
		Collection<Double> c1=	new ArrayList<Double>();//upcasting
		c1.add(45.9);
		c1.add(56.2);
		c1.add(10.63);
		c1.add(1.65);
		c1.add(8.9674);
		System.out.println(c1);
		
		
		Iterator<Double> c2=	c1.iterator();
	
		while(c2.hasNext())
		{
			System.out.println(c2.next());
		}
		

		
	}
}
