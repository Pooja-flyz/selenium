package testng;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Datepicker {
	
WebDriver driver;

	
    @BeforeClass
    public void setUp() {
    	
        driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Datepicker.html");

    }

    @Test
    public void test()
    {
    	
    	driver.findElement(By.id("datepicker1")).click();
    	while(true)
    	{
    		String mnth = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
    		String exp = "April 2027";
    		if(mnth.equals(exp))
    		{
    			System.out.println(mnth);
    			break;
    		}
    		else
    		{
    			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
    			
    		}
    	}
    		List<WebElement> datelist = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
    		
    		for(WebElement d :datelist)
    		{
    			String date = d.getText();
    			if(date.equals("20"))
    			{
    				d.click();
    				break;
    			}
    		
    	}
    	
    	
    }
}
