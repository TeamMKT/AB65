package collectionprograms;

import java.util.ArrayList;

public class ArrayListProgram9 
{
	public static void main(String[] args) 
	{
	
		
		ArrayList<Character> a1=new ArrayList<Character>();
		a1.add('A');
		a1.add('D');
		a1.add('A');
		a1.add('P');
		a1.add('J');
		
		System.out.println(a1);
		
		ArrayList<Character> a2=new ArrayList<Character>();
		a2.add('Q');
		a2.add('H');
		a2.add('K');
		a2.add('G');
		a2.add('E');
		System.out.println(a2);

		a1.remove(0);
		System.out.println("After removing indexing 0->"+a1);
a1.remove('P');
		System.out.println("After removing the object P->"+a1);

		
	}
}
