package Rohil.Sri_Anu_Constructions;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class scrrenshot extends Base_Class {

	public  void takess(String testName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File source =ts.getScreenshotAs(OutputType.FILE);
		File dest =  new File("E:\\Rohil\\Practical\\Sri_Anu_Constructions\\Screenshots\\" + time + ".png" );
		FileUtils.copyFile(source, dest);

       
	}
}
