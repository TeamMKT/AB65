package collectionprograms;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class ListQuestion 
{
	public static void main(String[] args) 
	{
		List l1=	new ArrayList();
		l1.add(100);
		l1.add(200);
		l1.add(4);
		l1.add(100);
		l1.add(63);
		System.out.println(l1);
		
		Set s1=new HashSet(l1);
		System.out.println(s1);

	}
}
