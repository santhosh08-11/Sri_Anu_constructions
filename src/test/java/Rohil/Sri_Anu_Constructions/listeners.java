package Rohil.Sri_Anu_Constructions;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class listeners implements ITestListener {
	@Override
	public void onTestFailure(ITestResult result){
		scrrenshot sc = new scrrenshot();
		try {
			sc.takess(result.getName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}


