package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.amazon.in");
		Thread.sleep(4000);
		WebElement e1=	driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toys");
		Thread.sleep(2000);
		WebElement e2=	driver.findElement(By.id("nav-search-submit-button"));
		e2.click();
	}
}
