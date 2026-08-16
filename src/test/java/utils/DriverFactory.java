package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;

public final class DriverFactory {

    private static AndroidDriver driver;

    private DriverFactory() {}

    public static AndroidDriver startDriver() throws MalformedURLException {
        String appPath = Path.of(
                System.getProperty("user.dir"),
                "apps",
                "Android.SauceLabs.Mobile.Sample.app.2.7.1.apk"
        ).toAbsolutePath().toString();

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(System.getProperty("deviceName", "Android Emulator"))
                .setApp(appPath)
                .setNoReset(false)
                .autoGrantPermissions();

        driver = new AndroidDriver(
                new URL(System.getProperty("appiumUrl", "http://127.0.0.1:4723")),
                options
        );

        return driver;
    }

    public static AndroidDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver has not been initialized.");
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
