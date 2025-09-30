package testCases;

import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import pageObjects.DashBoardPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {
	
	@Test
	public void verify_login()
	{
		LoginPage lp=new LoginPage(driver);
		lp.EnterUsername(p.getProperty("username"));
		lp.EnterPassword(p.getProperty("password"));
		lp.clickButton();
		DashBoardPage db=new DashBoardPage(driver);
		db.clickPIP();
		
	}
}
