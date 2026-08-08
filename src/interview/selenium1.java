package interview;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.suite.api.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class selenium1 {

//	public static void main(String[] args) {
		// TODO Auto-generated method stub

	ChromeDriver driver;
	
	@BeforeAll
	public void setup()
	{
		
		driver = new ChromeDriver();
//	driver.get("https://www.instagram.com/");
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	
	}
	@Test
	public void test2()
	{
		String title = driver.getTitle();
		System.out.println(title);
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
	}
	
	@Test
	public void test3()
	{
		WebElement user = driver.findElement(By.xpath("//*[@id=\"_R_32d9lplcldcpbn6b5ipamH1_\"]"));
		user.sendKeys("asdfaa");
		WebElement pswd = driver.findElement(By.xpath("//*[@id=\"_R_33d9lplcldcpbn6b5ipamH1_\"]"));
		pswd.sendKeys("1234");
		WebElement sub = driver.findElement(By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]"));
		sub.click();
	}
	
	@Test
	public void test4()
	{
		WebElement idloc = driver.findElement(By.id("_R_32d9lplcldcpbn6b5ipamH1_"));
		WebElement nameloc = driver.findElement(By.name(""));
		WebElement Xpathloc = driver.findElement(By.xpath("//*[@id='']"));
		
	}
//	
//	@Test
//	public void test5()
//	{
//		WebElement nameloc = driver.findElement(By.name("//*[contains(@name,'DOB_Day')]"));
//		Select day = new Select(nameloc);
//		day.selectByValue("20");
//		
//		
//		
	}
	
	
	
	

