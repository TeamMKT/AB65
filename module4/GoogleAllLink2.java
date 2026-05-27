package module4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleAllLink2 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.google.com");
		List<WebElement> list=	driver.findElements(By.tagName("a"));
		
		
		
		
		
		
		
		
		
		
		
		int count=	list.size();
		System.out.println(count);
		String s1=	list.get(0).getText();
		System.out.println(s1);
		for(int i=0;i<count;i++)
		{
		WebElement e2=	list.get(i);
		String url=	e2.getDomAttribute("href");
		String text=			e2.getText();
		System.out.println(url);
		System.out.println(text);
		}
		
	}
}
