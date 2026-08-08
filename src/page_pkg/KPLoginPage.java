package page_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPLoginPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement usernamefield;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement passwordfield;
	
	@FindBy(id="sub_logbtn")
	WebElement Loginbutton;
	
	
	public KPLoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void setValue(String username, String password)
	{
		
		usernamefield.sendKeys(username);
		passwordfield.sendKeys(password);
		
		
	}
	
	public void loginClick()
	{
		Loginbutton.click();
		
	}
	
	public String titleVerify()
	{
		return driver.getTitle();
	}
	
}
