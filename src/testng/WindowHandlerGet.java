package testng;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlerGet {

	
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() 
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
	}
	@Test
	public void test()
	{
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.instagram.com/");
		System.out.println(""+driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println("title="+driver.getTitle());
		
		ArrayList<String> li = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(1));
			
	}
}
