package rahulshettyacademy.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class Checkout extends Abstractcomponent{
	WebDriver driver;

	public Checkout(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//div[@class='field small']/div/following-sibling::input)[1]")
	WebElement cvv;
	
	@FindBy(xpath="(//input[@class='input txt'])[2]")
	WebElement name;
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="(//span[@class='ng-star-inserted'])[2]")
	WebElement selectCountry;
	
	@FindBy (xpath="//a[contains(text(),'Place')]")
	WebElement placeOrder;
	
	
	public SuccessPage checkout(String cvvnum, String nameoncard, String coun) {
		cvv.sendKeys(cvvnum);
		name.sendKeys(nameoncard);
		Actions a= new Actions(driver);
		a.click(country).sendKeys(coun).build().perform();
		a.click(selectCountry).build().perform();
		placeOrder.click();
		SuccessPage success= new SuccessPage(driver);
		return success;
		
	}
	
	

}
