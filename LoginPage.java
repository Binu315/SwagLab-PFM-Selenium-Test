package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class LoginPage {

	protected WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		// User hard assertion
		
		String CurrentText = driver.getCurrentUrl();
		String ExpectedText = "https://www.saucedemo.com/";
		Assert.assertEquals(CurrentText, ExpectedText, "Condition Mismatch");
		System.out.println("we are in Login Page");
		
		
		
	}
	//Locate element in PMF
	@FindBy(id="user-name")
	private WebElement usernamefield;
	
	
	@FindBy(id="password")
	private WebElement passwordfield;
	
	@FindBy(id="login-button")
	private WebElement loginbtn;
	
	public void enterUser(String username) {
		usernamefield.sendKeys(username);
		System.out.println("Username set Completed");
	
	}
	
	public void enterPassword(String password) {
		passwordfield.sendKeys(password);
		System.out.println("Username set Completed");
	
	}
	
	public void clickLogin() {
		loginbtn.click();
	}
	
	public void login(String username, String password) {
        enterUser(username);
        enterPassword(password);
        clickLogin();             
}
	
}
