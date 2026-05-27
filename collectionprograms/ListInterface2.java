package collectionprograms;

import java.util.ArrayList;
import java.util.List;

public class ListInterface2 
{
	public static void main(String[] args) 
	{
			
		List<Integer> l1=new ArrayList<Integer>();//upcasting
		l1.add(45);
		l1.add(78);
		l1.add(55);
		l1.add(90);
		l1.add(13);
		l1.add(13);
		l1.add(null);
		System.out.println(l1);
		//List->indexing
		//maintain the order of insertion
		//accepts duplicates
		//it accepts null
		
	}
}
