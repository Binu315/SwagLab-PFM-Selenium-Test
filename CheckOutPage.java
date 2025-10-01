package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;




public class CheckOutPage {

	protected WebDriver driver;

	public CheckOutPage(WebDriver driver) throws InterruptedException {
	this.driver = driver;
	PageFactory.initElements(driver,this);
		

	}
	
	
	@FindBy(xpath=("/html/body/div/div/div/div[1]/div[1]/div[3]/a"))
	private WebElement cartIcon;
	
	@FindBy(id="checkout")
	private WebElement checkOutbtn;
	
	@FindBy(id="first-name")
	private WebElement firstName;
	
	@FindBy(id="last-name")
	private WebElement lastName;
	
	@FindBy(id="postal-code")
	private WebElement postCode;
	
	@FindBy(id="continue")
	private WebElement continueBtn;
	
	@FindBy(xpath=("/html/body/div/div/div/div[2]/div/div[2]/div[9]/button[2]"))
	private WebElement finishBtn;
	
	@FindBy(xpath=("/html/body/div/div/div/div[2]/h2"))
	private WebElement thanksmsg;
	
	@FindBy(id="back-to-products")
	private WebElement backHome;
	

	public void CheckOut() throws InterruptedException {

		// Click Cart Icon
		cartIcon.click();
		
		// hard assertion
		String expectedURL = "https://www.saucedemo.com/cart.html";
		String currentUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedURL, currentUrl);
		System.out.println("Navigated to Cart-page successfully.");
		Thread.sleep(3000);

		// click checkout button
		checkOutbtn.click();
		
		// Hard assertion checkout page
		String expectedURL1 = "https://www.saucedemo.com/checkout-step-one.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(expectedURL1, currentURL);
		System.out.println("Navigated to Checkout page successfully.");
		Thread.sleep(3000);

        //checkout info
		firstName.sendKeys("Meher");
		lastName.sendKeys("Afroz");
		postCode.sendKeys("1216");
        Thread.sleep(4000);
        
        //click continue button
		continueBtn.click();
		Thread.sleep(5000);

		// Hard assertion checkout-Overview page
		String expectedUrl = "https://www.saucedemo.com/checkout-step-two.html";
		String currentUrl1 = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl,currentUrl1);
		System.out.println("Navigated to Checkout: Overview Page successfully.");
		Thread.sleep(3000);

		// click finish button
		finishBtn.click();

		// Hard assertion checkout-complete page assertion
		String expectedurl = "https://www.saucedemo.com/checkout-complete.html";
		String currenturl = driver.getCurrentUrl();
		Assert.assertEquals(expectedurl,currenturl);
		System.out.println("Checkout: Complete!  successfully.");
		Thread.sleep(3000);
		
		// get Thanks for order text
		String Current = thanksmsg.getText();
		String ActualText = "Thank you for your order!";
		Assert.assertEquals(ActualText, Current );
		System.out.println("Order Complete");
	    Thread.sleep(3000);
	    
	 // click Back Home  button 
	    backHome.click();
		Thread.sleep(3000);
		
		// ProductPage Hard Assertion getCurrenturl()
		String expecteduRl = "https://www.saucedemo.com/inventory.html";
		String currentuRl = driver.getCurrentUrl();
		Assert.assertEquals(expecteduRl, currentuRl);
		System.out.println("Back Home successfully.");
		Thread.sleep(2000);

	}

	

}
