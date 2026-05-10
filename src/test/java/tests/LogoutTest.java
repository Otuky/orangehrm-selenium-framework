package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutTest() {

        setUp();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
            dashboardPage.isDashboardDisplayed(),
            "Dashboard was not displayed before logout"
        );

        dashboardPage.logout();

        System.out.println("Logout test passed");

        tearDown();
    }
}