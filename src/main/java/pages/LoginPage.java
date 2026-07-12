package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;
	// private WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;

	}

	private By userName = By.name("username");
	private By passWord = By.name("password");
	private By loginBtn = By.xpath("//button[@type='submit']");

	public void fillUsername(String user) {
		driver.findElement(userName).sendKeys(user);

	}

	public void fillPassword(String pass) {
		driver.findElement(passWord).sendKeys(pass);

	}

	public void clickloginBtn() {
		driver.findElement(loginBtn).click();

	}

}
