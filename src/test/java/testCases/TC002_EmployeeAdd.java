package testCases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pageObjects.PIMPage;
import pageObjects.EmployeeListPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

import utilities.dataProviders;

public class TC002_EmployeeAdd extends BaseClass {
	
	
	@Test(dataProvider="testData", dataProviderClass=dataProviders.class)
	public void add_Employee(String Uname,String Mname,String Lname) throws InterruptedException
	{
		PIMPage add=new PIMPage(driver);
		add.AddEmployee();
		add.EnterFirstName(Uname);
		add.EntermiddleName(Mname);
		add.EnterLastName(Lname);
		
		//add.EnterEmployeeId(Id);
		add.ClickOnSave();
		Thread.sleep(2000);
		
		EmployeeListPage el=new EmployeeListPage(driver);
		el.ClickEmployeeList();
		Thread.sleep(2000);
		List<WebElement> firstNames=driver.findElements(By.xpath("//div[@class='card-center']/div[2]/div/div/div[text()='First (& Middle) Name']/following-sibling::div"));
		
		List<WebElement> lastNames=driver.findElements(By.xpath("//div[@class='card-center']/div[2]/div/div/div[text()='Last Name']/following-sibling::div"));
		String expectedName=Uname.trim()+" "+Mname.trim();
		boolean flag=false;
		for(int i=0;i<firstNames.size();i++)
		{
			String actualFName=firstNames.get(i).getText().trim();
			String actualLName=lastNames.get(i).getText().trim();
			if(actualFName.equalsIgnoreCase(expectedName) && actualLName.equalsIgnoreCase(Lname))
			{
				flag=true;
				System.out.println("Name Verified");
			}
		}
		
	}

}
