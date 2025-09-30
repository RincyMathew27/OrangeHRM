package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeeListPage extends BasePage{
	
	
	public EmployeeListPage(WebDriver driver)
	{
		super(driver);
	}
	
	 JavascriptExecutor js = (JavascriptExecutor) driver;
	 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	 

	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[2]/a") WebElement employeeList;
	
	public void ClickEmployeeList()
	{
		employeeList.click();
		wait.until(ExpectedConditions.elementToBeClickable(employeeList));
		js.executeScript("window.scrollBy(0,900)");
	}
}
