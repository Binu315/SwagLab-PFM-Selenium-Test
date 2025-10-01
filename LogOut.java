package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class LogOut {
	protected WebDriver driver;

	public LogOut(WebDriver driver) throws InterruptedException {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id="react-burger-menu-btn")
	private WebElement menu;
	
	@FindBy(id="logout_sidebar_link")
	private WebElement logoutlink;
	
	public void CheckLogOut() throws InterruptedException {

		String ExpectedURL = "https://www.saucedemo.com/inventory.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, currentURL);
		System.out.println("Product Page URL assertion complete successfully.");
		Thread.sleep(5000);
		
		//Click menu
		menu.click();
		Thread.sleep(2000);
		
		//Click Logout from sidebar
		logoutlink.click();
	
	
	//Check user navigated to login page or not
	String expectedurl="https://www.saucedemo.com/";
	String currenturl= driver.getCurrentUrl();
	Assert.assertEquals(expectedurl,currenturl);
	System.out.println("user is redirected to the login page.");
	Thread.sleep(2000);	
}
	
}
