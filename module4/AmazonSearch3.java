package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch3 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.amazon.in");
		Thread.sleep(4000);
		
		driver.navigate().to("https://www.amazon.in/s?k=sohe&crid=156AZ5ICGHUW5&sprefix=s%2Caps%2C397&ref=nb_sb_noss_2");
	}
}
