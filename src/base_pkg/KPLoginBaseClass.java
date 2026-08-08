package base_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.KPAddPropertyPage;
import page_pkg.KPLoginPage;

public class KPLoginBaseClass {

	public static WebDriver driver;
	public KPLoginPage lp;
	public KPAddPropertyPage ap;
	public WebDriver wait;
	
	@BeforeTest
	public void baseclass()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
		
	}
	
	
	@BeforeMethod
	public void mthd()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		 lp = new KPLoginPage(driver);
		 ap = new KPAddPropertyPage(driver);
	}
	
	
}
