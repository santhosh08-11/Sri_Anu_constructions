package Rohil.Sri_Anu_Constructions;

import org.testng.annotations.Test;

public class footer extends Base_Class {
	@Test
	public void foot() {
		obj.home.click();
		obj.ffacebook.click();
		s.assertTrue(driver.getCurrentUrl().contains("facebook"));
		obj.finsta.click();
		s.assertTrue(driver.getCurrentUrl().contains("instagram"));
		obj.flinkedin.click();
		s.assertTrue(driver.getCurrentUrl().contains("linkedin"));
		obj.fmedium.click();
		s.assertTrue(driver.getCurrentUrl().contains("medium"));
		obj.fquora.click();
		s.assertTrue(driver.getCurrentUrl().contains("quora"));
		s.assertAll();
	}

}
