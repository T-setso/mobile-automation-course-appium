package Base;

import Utilities.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver; // This driver will control the mobile device/browser.


    @BeforeMethod
    //This method is responsible for setting up the test environment before each test method runs.
    //It initializes the Appium driver and sets an implicit wait time to ensure that elements have enough time to load before interactions are attempted.
    public void setUp() {
        driver = DriverFactory.initializeDriver();// This initializes the Appium driver using the DriverFactory class and also getting the driver instance to be used in the tests.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// This sets an implicit wait time of 10 seconds, which means that the driver will wait up to 10 seconds for elements to be present before throwing a NoSuchElementException.
    }

    @AfterMethod
    //This method is responsible for cleaning up after the test execution. It quits the driver session.
    public void tearDown() {
        DriverFactory.quitDriver();// This calls the quitDriver method from the DriverFactory class, which checks if the driver is not null and then quits the session, effectively closing the connection to the mobile device or emulator.
    }
}