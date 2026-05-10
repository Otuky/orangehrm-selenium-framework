package tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        setUp();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
        	    dashboardPage.isDashboardDisplayed(),
        	    "Dashboard was not displayed after login"
        	);

        	System.out.println("Login test passed");

        tearDown();
    }
}