package Rohil.Sri_Anu_Constructions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class contact extends Base_Class{
	@Test
	public void fourth() {
		obj.contact.click();
		wait.until(ExpectedConditions.urlContains("contact"));
		obj.name.sendKeys("Santhosh");
		obj.email.sendKeys("santhoshbmbj@gmal.com");
		obj.phone.sendKeys("9688635343");
		obj.message.sendKeys("dsadsagdy");
		obj.sendnow.click();
	}

}
