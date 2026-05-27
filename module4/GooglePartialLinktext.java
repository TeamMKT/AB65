package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GooglePartialLinktext 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.google.co.in");
		WebElement e1=	driver.findElement(By.partialLinkText("Search"));
		e1.click();
	}
}
