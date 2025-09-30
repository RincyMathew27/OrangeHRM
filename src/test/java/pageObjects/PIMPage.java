package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage extends BasePage{
	
	public PIMPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//header[@class='oxd-topbar']/div[2]//ul/li[3]/a") WebElement AddEmployee;
	
	@FindBy(xpath="//div[@class='oxd-input-group']/div[2]/div[1]/div[2]/input") WebElement FirstName;
	@FindBy(xpath="//div[@class='oxd-input-group']/div[2]/div[2]/div[2]/input") WebElement MiddleName;
	@FindBy(xpath="//div[@class='oxd-input-group']/div[2]/div[3]/div[2]/input") WebElement LastName;
	@FindBy(xpath="//div[@class='oxd-grid-2 orangehrm-full-width-grid']/div/div/div[2]/input") WebElement EmployeeId;
	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]") WebElement saveBtn;
	
	
	public void AddEmployee()
	{
		AddEmployee.click();
	}
	public void EnterFirstName(String firstName)
	{
		FirstName.sendKeys(firstName);
	}
	public void EntermiddleName(String middleName)
	{
		MiddleName.sendKeys(middleName);
	}
	public void EnterLastName(String lastName)
	{
		LastName.sendKeys(lastName);
	}
	public void EnterEmployeeId(int id)
	{
		//wait.until(ExpectedConditions.elementToBeClickable(EmployeeId));
		EmployeeId.clear();
		EmployeeId.sendKeys(String.valueOf(id));
	}
	public void ClickOnSave()
	{
		saveBtn.click();
	}
	
	
	

}
