package testng;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG_Demo {
	
	ChromeDriver driver;
	
	@BeforeClass
	
	public void setup()
	{
		driver = new ChromeDriver();
		
	}
	
	
	@BeforeMethod
	public void urlloading()
	{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}

	
	@Test(priority = 3,invocationCount=2)
	public void content()
	{
		String src = driver.getPageSource();
		if (src.contains("@rediffmail.com"))
		{
			System.out.println("pass");
			System.out.println("----------------------------test 1");
		}
		else
		{
			System.out.println("Fail");
		}
//		WebElement con = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		
	}

	@Test (priority = 1,dependsOnMethods = {"content"})
	public void submitbutton()
	{
		WebElement button = driver.findElement(By.xpath("//*[@id=\"Register\"]"));
		boolean b = button.isEnabled();
		if (b)
		{
			System.out.println(" Create My Account Enable");
			System.out.println("------------------------test 2");
			
		}
		else
		{
			System.out.println("Disabled");
		}

	}
	
	@Test (priority =2)
	public void logo()
	{
		WebElement logo =  driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		boolean  l = logo.isDisplayed();
		if(l)
		{
			System.out.println("Logo displayed");
			System.out.println("---------------------test3");
		}
		else
		{
			System.out.println("not displayed");
		}
	}
	
	
	@AfterMethod
	public void  aftermethod()
	{
		System.out.println("just report");
	}
	@AfterClass
	public void Afterclass()
	{
		System.out.println("end");
	}
}

