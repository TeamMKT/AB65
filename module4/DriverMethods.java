package module4;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class DriverMethods 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.amazon.in");
				
				Thread.sleep(3000);
		String parentid=			driver.getWindowHandle();
		System.out.println(parentid);
		Set<String> paentchildid=	driver.getWindowHandles();
		System.out.println(paentchildid);
		String title=	driver.getTitle();
		System.out.println(title);
		System.out.println(driver.getCurrentUrl());	
		
	}
}
