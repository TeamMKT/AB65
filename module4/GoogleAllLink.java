package module4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleAllLink 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.google.com");
		List<WebElement> list=	driver.findElements(By.tagName("a"));
		
		int count=	list.size();
		System.out.println(count);
		
		list.get(list.size()-1).click();
		
		
		
		
	}
}
