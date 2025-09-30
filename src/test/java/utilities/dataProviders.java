package utilities;

import org.testng.annotations.DataProvider;

public class dataProviders {
	
	@DataProvider(name="testData")
	public Object[][] getData()
	{
		return new Object[][] {
			
			{"Abin","Thomas","Mathew"},
			{"Ebin","Mathew","Paul"},
			{"Gena","Sara","Kurian"},
			{"Prakash","M","john"},
			
		};
	}

}
