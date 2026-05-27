package collectionprograms;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapInterface9 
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
		
		System.out.println("Iterating all keys using KeySet:");
		for( String s1:m1.keySet())
		{
			System.out.println(s1);
		}
		
		System.out.println("Iterating all vaules using Values:");
		for(Integer i1:m1.values())
		{
			System.out.println(i1);
		}
		
		System.out.println("Iterating all Key:Value Pair using EntrySet:");
		for(Entry<String,Integer> s2	:m1.entrySet())
		{
			System.out.println(s2);
		}
	}
}
