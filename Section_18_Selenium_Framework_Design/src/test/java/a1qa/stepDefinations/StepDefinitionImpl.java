package a1qa.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import a1qa.TestComponents.BaseTest;
import a1qa.pageobjects.CartPage;
import a1qa.pageobjects.CheckoutPage;
import a1qa.pageobjects.ConfirmationPage;
import a1qa.pageobjects.LandingPage;
import a1qa.pageobjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatalogue productcatalouge;
	public ConfirmationPage confirmationpage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		
		landingPage=launchApplication();
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		 
		productcatalouge = landingpage.loginApplication(username, password);
		
	}
	
	@When("^When I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		
		List<WebElement> products = productcatalouge.getProductList();
		productcatalouge.addProductToCart(productName);
	}
	
	@When("^And Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) throws InterruptedException {
		
		CartPage cartpage = productcatalouge.gotoCartPage();

		Boolean match = cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.selectCountry("ban", "Bangladesh");
		confirmationpage = checkoutpage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_comfirmationPage(String string) {
		
		String confMessg = confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confMessg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
		
	}

}
