package rahulshettyacademy;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Driver;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjectmodel.CartPage;
import rahulshettyacademy.pageobjectmodel.Checkout;
import rahulshettyacademy.pageobjectmodel.MyOrders;
import rahulshettyacademy.pageobjectmodel.ProductCatalog;
import rahulshettyacademy.pageobjectmodel.SuccessPage;

public class Placeorder extends BaseTest{

	
	@Test(enabled =true,groups= {"smoke"},dataProvider="getData")
	public void createOrder(HashMap <String,String> input) throws IOException {
		
//		String productName = "ZARA COAT 3";
		ProductCatalog loadItems = login.userLogin(input.get("email"), input.get("password"));
		loadItems.waitforProduct();
		loadItems.filterProduct(input.get("prodName"));
		loadItems.addtoCart(input.get("prodName"));
		loadItems.waitforcarticon();
		CartPage checkProd = loadItems.clickCarticon();
		Boolean flag = checkProd.checkItem(input.get("prodName"));
		Assert.assertTrue(flag);
		Checkout pay = checkProd.gotocheckout();
		SuccessPage success= pay.checkout("987", "Rajavelu", "Ind");
		String text= success.verifysuccessText();
		AssertJUnit.assertEquals(text, "THANKYOU FOR THE ORDER.");
	}
	
@Test(dependsOnMethods = {"createOrder"},enabled =true)
public void verifyOrders() {
	String productName = "ADIDAS ORIGINAL";
	ProductCatalog loadItems = login.userLogin("rajavelu20592@gmail.com", "Raja@1992");
	MyOrders mo= loadItems.ordersMenu();
	mo.getOrderProductName(productName);
	

}
//@DataProvider()
//public Object[][] getData() {
//return new 	Object[][] {{"rajavelu20592@gmail.com","Raja@1992","ZARA COAT 3"},{"rajavelu20592@gmail.com","Raja@1992","IPHONE 13 PRO"}};
//}
	
//@DataProvider()
//public Object[][] getData() {
//	HashMap <String,String> map = new HashMap<String,String>();
//	map.put("email", "rajavelu20592@gmail.com");
//	map.put("password", "Raja@1992");
//	map.put("prodName", "ZARA COAT 3");
//	
//	HashMap <String,String> map1 = new HashMap<String,String>();
//	map1.put("email", "rajavelu20592@gmail.com");
//	map1.put("password", "Raja@1992");
//	map1.put("prodName", "IPHONE 13 PRO");
//return new 	Object[][] {{map},{map1}};
//}




@DataProvider()
public Object[][] getData() throws IOException {
	
	List <HashMap<String,String>> data=  getJSONData("/Users/rajavelusampathkumar/eclipse-workspace/FrameworkSelenium/src/test/java/rahulshettyacademy/data/PurchaseOrder.json");
	
	
return new 	Object[][] {{data.get(0)},{data.get(1)},{data.get(2)}};
}

}
