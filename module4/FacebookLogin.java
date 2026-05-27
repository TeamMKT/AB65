package module4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		WebElement username=	driver.findElement(By.name("email"));
		username.sendKeys("stbymkt@gmail.com");
		Thread.sleep(2000);
		WebElement password=	driver.findElement(By.name("pass"));
		password.sendKeys("manish12345" +Keys.ENTER);
	}
}
