package rahulshettyacademy;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjectmodel.CartPage;
import rahulshettyacademy.pageobjectmodel.ProductCatalog;
import rahulshettyacademy.TestComponents.Retry;


public class ErrorValidations extends BaseTest{
	@Test(enabled=true,retryAnalyzer=Retry.class)
	public void LoginValidations() throws IOException, InterruptedException {
		ProductCatalog loadItems = login.userLogin("priya@gmail.com", "Priya!1996");
		Assert.assertEquals(login.getErrorMessage(), "Incorrect email or password."); 
	}
	
	//Testcase #2
	@Test(enabled=true)
	public void verifyProductcart() {
		String productName = "ZARA COAT 3";
		ProductCatalog loadItems = login.userLogin("rajavelu20592@gmail.com", "Raja@1992");
		loadItems.waitforProduct();
		loadItems.filterProduct(productName);
		loadItems.addtoCart(productName);
		loadItems.waitforcarticon();
		CartPage checkProd = loadItems.clickCarticon();
		Boolean flag = checkProd.checkItem("ZARA COAT 345");
		Assert.assertFalse(flag);
	}

}
