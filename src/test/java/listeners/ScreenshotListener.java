package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class ScreenshotListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

	    try {
	        Thread.sleep(1000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }

	    BaseTest baseTest = new BaseTest();

	    baseTest.takeScreenshot(result.getName());

	    System.out.println("Screenshot captured for failed test: " + result.getName());
	}
    }
