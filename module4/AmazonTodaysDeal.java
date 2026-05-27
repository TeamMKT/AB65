package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTodaysDeal 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.amazon.in");
		Thread.sleep(4000);
		WebElement e1=	driver.findElement(By.partialLinkText("Today's"));
		e1.click();
		
	}
}
