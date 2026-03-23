package Pages;

import io.appium.java_client.android.AndroidDriver;

public class LoginPage {

    private AndroidDriver driver;

    // Constructor: receives the driver from the test
    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // Simple method to confirm the app session exists
    public boolean isAppOpened() {
        return driver != null;
    }
}
