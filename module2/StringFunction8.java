package module2;

import java.util.Arrays;

public class StringFunction8 
{
	public static void main(String[] args) 
	{
		String a="auto";
		        //0123
		char [] c1=	a.toCharArray();
		//[a,u,t,o]
		//String name="manish"
		//char array->[m,a,n,i,s,h]
		
		System.out.println(c1[0]);
		
		System.out.println(c1[1]);
		System.out.println(c1[2]);
		System.out.println(c1[3]);
		
		
		String b="automation";
		char [] c2=	b.toCharArray();
		
		for(int i=0;i<c2.length;i++)
		{
			System.out.println(c2[i]);
		}
		System.out.println(Arrays.toString(c1));
		System.out.println(Arrays.toString(c2));
		
	}
}
