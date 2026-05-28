package Rohil.Sri_Anu_Constructions;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class services extends Base_Class implements ITestListener{
	
	@Test
	public void second() {
		obj.services.click();
		wait.until(ExpectedConditions.visibilityOf(obj.marriageviewmore));
		obj.marriageviewmore.click();
		obj.hospital_viewmore.click();
		obj.hotelsviewmore.click();
		obj.warehouseviewmore.click();
		obj.workshopviewmore.click();
		obj.poultryviewmore.click();
		obj.individualvillasviewmore.click();
		obj.apartmentviewmore.click();
		obj.bunglowviewmore.click();
	}

}
