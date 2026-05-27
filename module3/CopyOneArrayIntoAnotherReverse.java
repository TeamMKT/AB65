package module3;

import java.util.Arrays;

public class CopyOneArrayIntoAnotherReverse
{
	public static void main(String[] args) 
	{
	
		int [] input=new int[4];//human input at run time
		input[0]=45;
		input[1]=100;
		input[2]=40;
		input[3]=500;

		int [] output=new int[input.length];
		
	for(int i=0,j=input.length-1;i<input.length;i++,j--)
	{
		//i->0 to 3-i++
		//j=3 to 0-j--
		output[j]	=input[i];
	}	
//Input:[1,2,3,4]
//		output:[4,3,2,1]
	System.out.print("Your input Array is:");
	System.out.println(Arrays.toString(input));
	System.out.print("Your reversed Array is:");
	System.out.println(Arrays.toString(output));
		
	}
}
