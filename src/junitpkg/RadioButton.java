package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {
	
	

	ChromeDriver driver;
	
	
	@BeforeEach
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void radiobutton()
	{
		WebElement radio = driver.findElement(By.xpath("//*[@value='m']"));
		boolean r = radio.isSelected();
		if(r)
		{
			System.out.println("male radio button is selected");
		}
		else
		{
			System.out.println("Not Selected");
		}
	}
	
	@Test
	public void logodisplay()
	{
		WebElement logo =  driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean  l = logo.isDisplayed();
		if(l)
		{
			System.out.println("Logo displayed");
		}
		else
		{
			System.out.println("not displayed");
		}
	}

	
	@Test
	public void createbutton()
	{
		WebElement button = driver.findElement(By.xpath("//*[@id='Register'] "));
		boolean b = button.isEnabled();
		if (b)
		{
			System.out.println(" Create My Account Enable");
			
		}
		else
		{
			System.out.println("Disabled");
		}
	}
	
}
