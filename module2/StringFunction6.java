package module2;
public class StringFunction6 
{
	public static void main(String[] args) 
	{
		String a="manual";
		//to check if your string starts with A or not
		boolean b1=	a.matches("m(.*)");
		System.out.println(b1);
		
		//to check if the string ends with m
		boolean b2=a.matches("(.*)l");
		System.out.println(b2);
		
		
		//to check if the sting starts with https or not
		//https://www.google.com/
		String url="https://www.amazon.in/Nike-Court-Vision-NN-WHITE-BLACK-DH2987-101-9/dp/B098F6QPLK/ref=sr_1_1_sspa?crid=TG8Z0FCAWLFB&dib=eyJ2IjoiMSJ9.QGAHeiAe-iMdZ0aJUr8zxz1MVRa0BaHrJeIlqbyM6slGO5ajjT-aVsXT561UPsoDD7kk7unRtcpQ4GjOO7KXrBaAImXB7MfAFn2AEExeEE5_qzvEJkgcCXjq-lhRZArt_rPLtMh4zBwBXt_4lqMY2Kui_nSeG2_lwy6RVb6UL71oYlA3vpl3xubIimEOXVDsBaoK8Y1jt1QbSgc3D5oG26puSF0c-7ouOxXzH1pnmqVgh1qwyG0HQGfLHPB5Pb1Jots13wyJPzpjfZl4kMJkWqTm7wavwCNnirY4PpQQj9M.JWMl5PURRnkfa9a5OFrnzEhyYRZnpFjdrPZo8YrnbjY&dib_tag=se&keywords=shoe&qid=1772549272&sprefix=s%2Caps%2C343&sr=8-1-spons&aref=cQVbwv4fBo&sp_csd=d2lkZ2V0TmFtZT1zcF9hdGY&th=1&psc=1";
		boolean b3=		url.matches("https(.*)");
		System.out.println(b3);
		
		String url1="https://www.amazon.in/cart/smart-wagon?newItems=554a7bec-60d7-403c-8d1b-0a1598f99d0a,1&ref_=sw_refresh";
		
		boolean b4=	url1.matches("(.*)Automation(.*)");
		System.out.println(b4);
		
		
		String s2="aman";
		boolean b5=		s2.matches("....");
		System.out.println(b5);
	}
}
