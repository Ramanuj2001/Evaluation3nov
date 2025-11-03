package OrangeHRM;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTests {
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority =1)
	public void validLoginTest() {
		
		driver.findElement(By.xpath("//input[@name =\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name =\"password\"]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type =\"submit\"]")).click();
		
//		verifying page sucessfully login
		
		WebElement dashboard = driver.findElement(By.xpath("//h6[text()=\"Dashboard\"])"));
		Assert.assertTrue(dashboard.isDisplayed(),"dashboard is not visible");
	}
	
	@Test(priority =2)
	public void InvalidLoginTest() {
		
		driver.findElement(By.xpath("//input[@name =\"username\"]")).sendKeys("dmin");
		driver.findElement(By.xpath("//input[@name =\"password\"]")).sendKeys("amin123");
		driver.findElement(By.xpath("//input[@name =\"submit\"]")).click();
		
//		verifying it
		
		List<WebElement> err = driver.findElements(By.xpath("//p[text()=\"invalid crendials\"]"));
		Assert.assertEquals(err, "inavlid Credentials");
		
	    
	}
	@AfterMethod
	public void tearDown() {
		if(driver != null)
			driver.quit();
	}
	
	

}
