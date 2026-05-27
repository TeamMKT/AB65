package collectionprograms;

import java.util.ArrayList;

public class ArrayListProgram12 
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
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Kalpana");
		a2.add("Jayanth");
		a2.add("jyoti");
		a2.add("Harish");
		a2.add("Gayatri");
		System.out.println(a2.size());
		a2.addAll(a1);
		
		boolean b1=	a2.contains("jyoti");
		System.out.println(b1);
		
		boolean b2= a2.containsAll(a1);
		System.out.println(b2);
	}
}
