package tests;

import org.testng.annotations.Listeners;
import listeners.ScreenshotListener;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;

@Listeners(ScreenshotListener.class)
public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        setUp();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("WrongUser");
        loginPage.enterPassword("WrongPass");
        loginPage.clickLogin();

        Assert.assertTrue(
        	    loginPage.isInvalidLoginMessageDisplayed(),
        	    "Invalid login error message was not displayed"
        	    	);

        	System.out.println("Invalid login test passed");
        	takeScreenshot("InvalidLoginTest");
        	
        	tearDown();
    }
}