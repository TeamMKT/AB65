package module3;
import java.util.Arrays;
public class ArrayProgram
{
	public static void main(String[] args) 
	{
	//datatype [] variable=new datatype[size];
		
		int age=20;
		age=21;
		System.out.println(age);
		age=22;
		System.out.println(age);
		age=23;
		System.out.println(age);
		age=24;
		System.out.println(age);
		age=25;
		System.out.println(age);
		
		
		int [] rollno=new int[4];
		rollno[0]=45;
		rollno[1]=100;
		rollno[2]=40;
	
	
		String [] name=new String[4];
		name[0]="Akshay";
		name[1]="Pavan";
		name[2]="Sonali";
		name[3]="Deepika";

			
		System.out.println(Arrays.toString(rollno));
		System.out.println(Arrays.toString(name));

		
		
	}
}
