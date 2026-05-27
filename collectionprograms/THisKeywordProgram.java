package collectionprograms;
public class THisKeywordProgram 
{
	int employeeId;
	double salary;
	String name;
	void employeeDetails(int employeeId,double salary, String name)
	{
		this.employeeId=employeeId;//local to global 
		this.salary=salary;
		this.name=name;
	}
	public static void main(String[] args) 
	{
		THisKeywordProgram t1=new THisKeywordProgram();
		t1.employeeDetails(121, 12.5, "Ram");
		System.out.println(t1.employeeId);
		System.out.println(t1.salary);
		System.out.println(t1.name);
	}
}
