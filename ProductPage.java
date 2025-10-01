package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;



	public class ProductPage {

		protected WebDriver driver;

		public ProductPage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver,this);

		}

		@FindBy(xpath=("/html/body/div/div/div/div[1]/div[2]/div/span/select"))
		private WebElement Dropdown;
		
		@FindBy(id=("add-to-cart-sauce-labs-fleece-jacket"))
		private WebElement fristproduct;
		
		@FindBy(id=("add-to-cart-sauce-labs-backpack"))
		private WebElement secondtproduct;
		
		@FindBy(xpath=("/html/body/div/div/div/div[1]/div[1]/div[3]/a"))
		private WebElement cartIcon;
		
		
		@FindBy(id=("remove-sauce-labs-backpack"))
		private WebElement removeIteam;
		
		@FindBy(xpath=("/html/body/div/div/div/div[1]/div[1]/div[3]/a/span"))
		private WebElement cartBadge;
		
		
		
		public void HighToLow() {
            
			
			Select select = new Select(Dropdown);
			select.selectByIndex(3);
			System.out.println("Dropdown complete");

		}

		public void BuyFirstProduct() {

			 fristproduct.click();
			System.out.println(" Fist item add to cart clicked");

		}

		public void BuySecondProduct() throws InterruptedException {
			secondtproduct.click();
			System.out.println("Second item add to cart clicked");

			// click cart icon
			cartIcon.click();

			
			String expectedUrl = "https://www.saucedemo.com/cart.html";
			String getUrl = driver.getCurrentUrl();
			Assert.assertEquals(expectedUrl, getUrl);
			System.out.println("Cart-page URL assertion completed successfully.");

			// remove an item
			 removeIteam.click();
			Thread.sleep(2000);
		
			//  Get the number from cart badge
			String itemCount =cartBadge.getText();
			//  Print the number
			System.out.println("Number of products in cart: " + itemCount);
			Thread.sleep(3000);
		}
}
