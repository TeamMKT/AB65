package collectionprograms;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayListProgram14 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Ram");
		a1.add("Alisha");
		a1.add("Naina");
		a1.add("Bheem");
		a1.add("Vishu");
		System.out.println(a1);	
		Iterator<String> itr=		a1.iterator();
			//hasnext->boolean next->object  remove
		//It is applicable to entire Collection
		//you can only do forward iteration
		System.out.println("Iteration using Iterator");	
	
		while(itr.hasNext())
			{
				System.out.println(itr.next());
			}
	
	
	}
}
