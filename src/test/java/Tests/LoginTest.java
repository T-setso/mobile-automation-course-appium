package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyAppLaunchesSuccessfully() {

        // Create object of LoginPage and pass driver
        LoginPage loginPage = new LoginPage(driver);

        // Verify that app launched
        Assert.assertTrue(loginPage.isAppOpened(), "App did not launch successfully");
    }
}