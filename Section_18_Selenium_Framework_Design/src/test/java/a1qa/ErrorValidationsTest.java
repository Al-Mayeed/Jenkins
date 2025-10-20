package a1qa;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import a1qa.TestComponents.BaseTest;
import a1qa.pageobjects.CartPage;
import a1qa.pageobjects.CheckoutPage;
import a1qa.pageobjects.ConfirmationPage;
import a1qa.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

		 
		@Test(groups= {"ErrorHandling"})
		public void LoginErrorValidation() throws IOException, InterruptedException {

		String productName = "ZARA COAT 3";
		landingpage.loginApplication("shahmayeed@gmal.com", "Admin1234!@");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
			
	}
		
		@Test
		public void ProductErrorValidation() throws IOException, InterruptedException {

			String productName = "ZARA COAT 3";
			ProductCatalogue productcatalouge = landingpage.loginApplication("shahmayeed@gmail.com", "Admin1234!@");

			List<WebElement> products = productcatalouge.getProductList();
			productcatalouge.addProductToCart(productName);
			CartPage cartpage = productcatalouge.gotoCartPage();
			Boolean match = cartpage.verifyProductDisplay("ZARA COAT 33");
			Assert.assertFalse(match);
			 
	}

}
