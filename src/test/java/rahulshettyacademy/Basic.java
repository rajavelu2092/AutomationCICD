package rahulshettyacademy;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String prod= "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("rajavelu20592@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Raja@1992");
		driver.findElement(By.id("login")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		System.out.println(driver.findElement(By.id("toast-container")).getText());
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("mb-3")));
		List<WebElement> products = driver.findElements(By.className("mb-3"));
//Using Stream
		WebElement pro = products.stream()
				.filter(s -> s.findElement(By.xpath("//div/h5/b")).getText().equals(prod)).findFirst()
				.orElse(null);
		pro.findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		System.out.println(driver.findElement(By.xpath("//div[@id='toast-container']")).getText());
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='toast-container']")).isDisplayed());
		String actual = driver.findElement(By.xpath("//div[@id='toast-container']")).getText();
		Assert.assertEquals(actual, "Product Added To Cart");
		driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]")).click();
		List <WebElement> cartItems= driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		String a = cartItems.stream().filter(s->s.getText().contains(prod)).map(s->s.getText()).collect(Collectors.toList()).get(0);
	    System.out.println(a);
		Assert.assertEquals(a, prod);
		
	driver.findElement(By.xpath("//li/button[@class='btn btn-primary']")).click();
	driver.findElement(By.xpath("(//div[@class='field small']/div/following-sibling::input)[1]")).sendKeys("987");
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("(//input[@class='input txt'])[2]"))));
	driver.findElement(By.xpath("(//input[@class='input txt'])[2]")).sendKeys("Rajavelu");
	
	driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("ind");
	driver.findElement(By.xpath("(//span[@class='ng-star-inserted'])[2]")).click();
	driver.findElement(By.xpath("//a[contains(text(),'Place')]")).click();
	String c= driver.findElement(By.xpath("//h1")).getText();
	Assert.assertEquals(c,"THANKYOU FOR THE ORDER.");
	driver.close();

//Using Loop and Conditional Statement

//for(int i=0; i<products.size();i++) {
//String a= driver.findElements(By.xpath("//div/h5/b")).get(i).getText(); 
//if (a.contains("ZARA")) {
//	driver.findElements(By.xpath("//button[@class='btn w-10 rounded']")).get(i).click();
//	
//}
// 
//}

	}

	private static String compareToIgnoreCase(String c) {
		// TODO Auto-generated method stub
		return null;
	}

}
