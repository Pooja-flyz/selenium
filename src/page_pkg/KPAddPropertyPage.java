package page_pkg;

import java.awt.AWTException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class KPAddPropertyPage {

	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement Addproperty;
	
	@FindBy(id = "proplabel")
	public WebElement propertylabel;
	
	@FindBy(id = "propcategory")
	 WebElement propertycategory;
	
	@FindBy(id = "district")
	 WebElement district;
	
	@FindBy(id = "proplocation")
	 WebElement propertylocation;
	
	@FindBy(id = "propaddress")
	WebElement propertyaddress;
	
	@FindBy(id = "introlabel")
	 WebElement propintrolabel;

	@FindBy(xpath = "//iframe")
	WebElement iframesummary;
	
	@FindBy(xpath = "/html/body")
	WebElement summaryelement;
	
	@FindBy(id = "userfile")
	WebElement fileuploadbutton;
	
	
	public KPAddPropertyPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public void addpropertyclick() throws InterruptedException
	{
		Thread.sleep(3000);
		Addproperty.click();
	}
	public void setvalues(String label,String address, String summary) throws InterruptedException, AWTException
	{
		propertylabel.sendKeys(label);
		Select categ = new Select(propertycategory);
		categ.selectByValue("3");
		
		Select dist = new Select(district);
		dist.selectByValue("3");
		Thread.sleep(2000);
		
		Select location = new Select(propertylocation);
		location.selectByValue("26");
		
		propertyaddress.sendKeys(address);
		propintrolabel.sendKeys(summary);
		driver.switchTo().frame(iframesummary);
		summaryelement.sendKeys("hi everyone");
		driver.switchTo().defaultContent();
		fileuploadbutton.sendKeys("\"C:\\Users\\pooja\\OneDrive\\Documents\\Pooja_DOC\\paintings\\MY PAINTINGS\\paint5.png\"");
		
		
		
	}
	
}
