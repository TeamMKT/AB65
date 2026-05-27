package collectionprograms;
class SenstiveInfirmation
{
	private	int age=10;//from 10 to 25
	
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	
	private String emailid="ram@gmail.com";

	public String getEmailid() 
	{
		return emailid;
	}
	public void setEmailid(String emailid) 
	{
		this.emailid = emailid;
	}
	
	
	
	
}
public class MetaAPI
{
		public static void main(String[] args) 
		{
			SenstiveInfirmation s1=new SenstiveInfirmation();
			s1.setAge(25);
			System.out.println(s1.getAge());
			s1.setEmailid("pooja@gmail.com");
			System.out.println(s1.getEmailid());
		}
}
