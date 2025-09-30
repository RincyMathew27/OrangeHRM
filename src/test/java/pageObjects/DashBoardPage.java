package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class DashBoardPage extends BasePage {
	
	public DashBoardPage(WebDriver driver) {
		super(driver);
	}
	Actions act=new Actions(driver);
	
	@FindBy(xpath="//div[@id='app']//aside/nav/div[2]//ul/li[2]/child::a") WebElement PIP;
	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i") WebElement User;
	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a") WebElement Logout;
	
	public void clickPIP()
	{
		
		act.moveToElement(PIP).perform();
		PIP.click();
	}
	
	public void ClickLogout()
	{
		act.moveToElement(User).perform();
		Logout.click();
		
		
	}

}
