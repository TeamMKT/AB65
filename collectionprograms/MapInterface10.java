package collectionprograms;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapInterface10 
{
	public static void main(String[] args) 
	{
		Map<String,Integer> m1=new HashMap<String,Integer>();
		m1.put("Maths", 94);
		m1.put("Sci", 94);
		m1.put("Eng", 85);
		m1.put("Hindi", 79);
		m1.put("Social", 74);
		System.out.println(m1);
		
	Set<Entry<String,Integer>> s2=	m1.entrySet();
		
	Iterator<Entry<String,Integer>> i2=		s2.iterator();
	System.out.println("Iterating the Map using Iterator:");
	while(i2.hasNext())
	{
		System.out.println(i2.next());
	}
	
	
	}
}
