package Rohil.Sri_Anu_Constructions;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;
@Listeners(listeners.class)
public class Base_Class {
	public static WebDriver driver;
	public static locators obj;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	public static Alert a;
	public static Robot r;
	public static SoftAssert s;
	
	@BeforeSuite
	public void Browser_Launch() throws AWTException {
		driver = new ChromeDriver();
		driver.get("https://anu-constructions.netlify.app/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		obj = PageFactory.initElements(driver, locators.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js=(JavascriptExecutor)driver;
		Robot r = new Robot();
		s = new SoftAssert();

		
	}
	
@AfterSuite
public void close_browser() {
	driver.quit();
}
}
