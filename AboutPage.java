package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AboutPage {
	  
	protected WebDriver driver;

	public AboutPage(WebDriver driver) throws InterruptedException {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement menuBtn;
	
	@FindBy(id="about_sidebar_link")
	private WebElement aboutLink;
	
	@FindBy(xpath=("/html/body/div[1]/div[4]/div/div/div[1]/div/div[1]/div[1]/h1"))
	private WebElement banner;
	
	public void About() throws InterruptedException {

		String ExpectedURL = "https://www.saucedemo.com/inventory.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, currentURL);
		System.out.println("Navigated to Inventory Page successfully.");
		Thread.sleep(5000);
		
		//Click menu
		menuBtn.click();
		Thread.sleep(2000);
		
		//Click Logout from sidebar
		aboutLink.click();
	
	
	//Check user navigated to login page or not
	String expectedurl="https://saucelabs.com/";
	String currenturl= driver.getCurrentUrl();
	Assert.assertEquals(expectedurl,currenturl);
	System.out.println("user is redirected to the about page.");
	Thread.sleep(2000);	
	
	//verify banner text
	
	String CurrentText=banner.getText();
	String ExpecteText="Build apps users love with AI-driven quality";
	Assert.assertEquals(ExpecteText,CurrentText, "Text Mismatch");
//	System.out.println("Invalid Credential");

	}
	
}

