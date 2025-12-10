package rahulshettyacademy.pageobjectmodel;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class MyOrders extends Abstractcomponent {
	WebDriver driver;

	public MyOrders(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//tbody/tr/th")
	List<WebElement> orderIDlist;

	@FindBy(xpath = "//label[@class='ng-star-inserted']")
	WebElement orderID;

	public Boolean getOrderProductName(String product) {
	
Boolean orderProduct= orderIDlist.stream().anyMatch(s->s.getText().contains(product));
return orderProduct;
		
	}


}
