package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataDrivenLoginTest {
	
WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@DataProvider(name = "lpginData")
	public Object [][] getData(){
		return new Object[][] {
			{
				"Admin", "admin123" ,true
			},
			{
				"Admin", "admin126773" ,false
			}
		};
		
	}
	
	@Test(dataProvider ="loginData")
	public void loginTest (String user , String pass , boolean shouldPass) {
		driver.findElement(By.xpath("//input[@name =\"username\"]")).sendKeys("user");
		driver.findElement(By.xpath("//input[@name =\"password\"]")).sendKeys("pass");
		driver.findElement(By.xpath("//input[@name =\"submit\"]")).click();

	 
}
	@AfterMethod
	public void tearDown() {
		if(driver != null)
			driver.quit();
	}
}
