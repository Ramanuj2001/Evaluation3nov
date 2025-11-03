package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowsandDownloadsTests {
	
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
		driver.findElement(By.xpath("//button[@name =\"submit\"]")).click();
	}
   
	
	@Test(priority =2)
	public void multipleWindowTest() {
		String mainWindow = driver.getWindowHandle();
		
		driver.switchTo().window("//button[@class=\"oxd-glass-button orangehrm-upgrade-button\"]");
	}
}
