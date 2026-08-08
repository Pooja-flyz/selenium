package test_pkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_pkg.KPLoginBaseClass;
import page_pkg.KPLoginPage;

public class KPLoginTest extends KPLoginBaseClass {
	
	@Test(priority = 1)
	public void loginsetup()
	{
//		KPLoginPage lp = KPLoginPage(drivers);
		lp.setValue("kiki@gmail.com", "12345");
		lp.loginClick();
	}

	@Test(priority = 2)
	public void titleVerification()
	{
		String title = lp.titleVerify();
		Assert.assertEquals(title, "Kerala Property");
	}
	
	

}
