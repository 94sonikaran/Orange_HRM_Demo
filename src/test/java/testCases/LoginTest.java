package testCases;

import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;

public class LoginTest extends TestBase {
	
	
	@Test
	public void TC_001_Login_With_Valid_Credential() {
		
		LoginPage lp = new LoginPage(driver);
		
		lp.fillUsername("Admin");
		lp.fillPassword("admin123");
		lp.clickloginBtn();
		
	}

}
