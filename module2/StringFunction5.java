package module2;
public class StringFunction5 
{
	public static void main(String[] args) 
	{
		String input="automation";
		String revrse="";
		for(int i=input.length()-1;i>=0;i--)
		{
			char c1=input.charAt(i);
			revrse=revrse+c1;
		}
		System.out.println("The input String is-> "+input);
		System.out.println("The output String is->"+revrse);

		/*i=5,c1=l,reverse=l
		 * i=4,c1=a,reverse=l+a=la
		 * i=3,c1=u,reverse=la+u=lau
		 * i=2,c1=n=r=lau+n=laun
		 * 1=1,c1=a,r=laun+a=launa
		 * i=0;c1=m,reverse=launa+m=launam
		 * */
		 
		
		
	}
}
