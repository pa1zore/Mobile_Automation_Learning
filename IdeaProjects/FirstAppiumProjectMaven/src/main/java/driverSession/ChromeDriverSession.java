package driverSession;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.CapabilityType;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ChromeDriverSession {

    public static AppiumDriver initializeDriver(String platformName) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(platformName);
        options.setAutomationName("UiAutomator2");
        options.setUdid("7b583adf");
        options.setCapability(CapabilityType.BROWSER_NAME, "Chrome");

        // Android 15 Stability - Forces Appium to leave existing data alone
        options.setNoReset(true);
        options.setFullReset(false);
        options.setCapability("appium:shouldTerminateApp", true);
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:dontStopAppOnReset", true);

        // Tells Appium to skip the initial setup of the device which often triggers 'clear'
        options.setCapability("appium:skipDeviceInitialization", true);

        // --- UPDATED CHROMEDRIVER OPTIONS TO BYPASS 'CLEAR' ERROR ---
        Map<String, Object> chromeOptions = new HashMap<>();
        chromeOptions.put("args", new String[]{
                "--no-first-run",
                "--no-default-browser-check",
                "--disable-fre" // Disables the "First Run Experience" pop-ups
        });

        // This is the key for Android 15: prevent the driver from trying to manage the data dir
        chromeOptions.put("androidKeepAppDataDir", true);
        options.setCapability("goog:chromeOptions", chromeOptions);
        // ------------------------------------------------------------

        // Chromedriver Manual Fix for Version 145
        String chromeDriverPath = "E:\\Automation_Tools\\Chrome\\chromedriver.exe";
//        options.setCapability("appium:chromedriverExecutable", chromeDriverPath);
        // for auto download chromedriver type while starting appium server in CMD
        // --allow-insecure chromedriver_autodownload
        options.setCapability("appium:chromedriverArgs", new String[]{"--disable-build-check"});

//        Map<String, String> mapping = new HashMap<>();
//        mapping.put("145.0.7632", chromeDriverPath);
//        options.setCapability("appium:chromedriverChromeMapping", mapping);

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }
}