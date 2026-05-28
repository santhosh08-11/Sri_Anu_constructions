package Rohil.Sri_Anu_Constructions;

import java.util.Set;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class header extends Base_Class {
	@Test
	public void head() throws InterruptedException {
		String parent = driver.getWindowHandle();
		//System.out.println(parent);
		obj.hface.click();
		driver.switchTo().window(parent);
		obj.hinsta.click();
		driver.switchTo().window(parent);
		obj.hlinked.click();
		driver.switchTo().window(parent);
		obj.hwhats.click();
		driver.switchTo().window(parent);
	}

}
