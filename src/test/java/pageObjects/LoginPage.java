package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {

	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='username']") WebElement Username;
	@FindBy(xpath="//input[@name='password']") WebElement Password;
	@FindBy(xpath="//button[@type='submit']") WebElement Button;
	
	
	
	
	
	public void EnterUsername(String Uname)
	{
		Username.sendKeys(Uname);
	}
	public void EnterPassword(String pwd)
	{
		Password.sendKeys(pwd);
	}
	public void clickButton()
	{
		Button.click();
	}
	
	
	
	
}
