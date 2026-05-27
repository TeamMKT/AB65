package module2;
public class StringReplace 
{
	public static void main(String[] args) 
	{
		String a="manual";
		String newanswer=	a.replace('m', 'M');
		System.out.println(newanswer);
		
		String b="manual testing";
		String h1=	b.replace("manual", "!@#$%^&");
		System.out.println(h1);
		
		String c="Manual";
		//remove all smaller letters 
		String c1=	c.replaceAll("[a-z]","Automation");
		System.out.println(c1);
		//remove all capital letters
		String c2=	c.replaceAll("[A-Z]","");
		System.out.println(c2);
		String d="k v no 2";
		String d1=		d.replaceAll("[0-9]", "Automation");
		//remove all numeric
		System.out.println(d1);
		
		
		
	}
}
