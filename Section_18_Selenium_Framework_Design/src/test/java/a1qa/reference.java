package a1qa;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import a1qa.pageobjects.CartPage;
import a1qa.pageobjects.CheckoutPage;
import a1qa.pageobjects.ConfirmationPage;
import a1qa.pageobjects.LandingPage;
import a1qa.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class reference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		String productName="ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		LandingPage landingpage=new LandingPage(driver);
		landingpage.goTo();
		landingpage.loginApplication("shahmayeed@gmail.com", "Admin1234!@");
		
		ProductCatalogue productcatalouge=new ProductCatalogue(driver);
		List<WebElement> products=productcatalouge.getProductList();
		productcatalouge.addProductToCart(productName);
		productcatalouge.gotoCartPage();
		
		CartPage cartpage=new CartPage(driver);
		Boolean match=cartpage.verifyProductDisplay(productName); 
		Assert.assertTrue(match);
		cartpage.goToCheckout();
		
		CheckoutPage checkoutpage=new CheckoutPage(driver);
		checkoutpage.selectCountry("ban", "Bangladesh");
		checkoutpage.submitOrder();
		
		ConfirmationPage confirmationpage=new ConfirmationPage(driver);
		String confMessg=confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confMessg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.quit();
		
		*/

	}

}
