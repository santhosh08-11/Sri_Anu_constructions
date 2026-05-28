package Rohil.Sri_Anu_Constructions;


import java.awt.event.KeyEvent;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class Home extends Base_Class {
	@Test
	public void home() throws InterruptedException {
		//js.executeScript("arguments[0].click();",obj.cwviewmore);
		obj.home.click();
		obj.cwviewmore.click();
		wait.until(ExpectedConditions.urlContains("services"));
		driver.navigate().back();
		obj.rbviewmore.click();
		wait.until(ExpectedConditions.urlContains("services"));
		driver.navigate().back();
		obj.pebviewmore.click();
		wait.until(ExpectedConditions.urlContains("services"));
		driver.navigate().back();
		obj.viewmore.click();
		wait.until(ExpectedConditions.urlContains("gallery"));
		driver.navigate().back();
		obj.dot1.click();
		obj.dot2.click();
		obj.getstarted.click();
		wait.until(ExpectedConditions.urlContains("contact"));
//	obj.contactus.click();
//		a = driver.switchTo().alert();
//		a.dismiss();
//		String parent = driver.getWindowHandle();
//		obj.mailus.click();
//		Thread.sleep(3000);
//
//		r.keyPress(KeyEvent.VK_ALT);
//		r.keyPress(KeyEvent.VK_F4);
//
//		r.keyRelease(KeyEvent.VK_F4);
//		r.keyRelease(KeyEvent.VK_ALT);
//		driver.switchTo().window(parent);
		
	}
	
}