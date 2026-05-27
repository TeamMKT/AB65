package module4;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchBrowsers 
{
	public static void main(String[] args)
	{
		ChromeDriver driver1=new ChromeDriver();			
		FirefoxDriver driver2=new FirefoxDriver();			
		EdgeDriver driver3=new EdgeDriver();			
		SafariDriver driver4=new SafariDriver();			
	}
}
