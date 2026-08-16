package tests;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.DriverFactory;

public abstract class BaseTest {

    protected AndroidDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() throws Exception {
        driver = DriverFactory.startDriver();
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
