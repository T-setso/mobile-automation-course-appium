package Utilities;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class DriverFactory {

    public static AndroidDriver driver;
    public static Properties properties;

    // This method loads config.properties
    public static void loadProperties() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/configs/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    // This method starts the Appium driver
    public static AndroidDriver initializeDriver() {
        try {
            // Load config file
            loadProperties();

            DesiredCapabilities caps = new DesiredCapabilities();

            // Read values from config file
            caps.setCapability("platformName", properties.getProperty("platformName"));
            caps.setCapability("appium:automationName", properties.getProperty("automationName"));
            caps.setCapability("appium:deviceName", properties.getProperty("deviceName"));
            caps.setCapability("appium:app", properties.getProperty("appPath"));

            // Start Appium session
            driver = new AndroidDriver(
                    new URL(properties.getProperty("appiumServerURL")),
                    caps
            );

            return driver;

        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    // Close driver
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}