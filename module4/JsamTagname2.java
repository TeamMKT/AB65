package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsamTagname2 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("file:///C:/Users/MKT/Desktop/learningHTML1.html");
		WebElement e1=	driver.findElement(By.tagName("a"));
		e1.click();
	}
}
