package driverSession;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

//public class CreateDriverSession {
//    public static void main(String[] args) throws MalformedURLException {
////        initializeDriver("Android");
//    }
//public static AppiumDriver initializeDriver(String platformName)throws MalformedURLException
//{
//    UiAutomator2Options options = new UiAutomator2Options();
//
//        options.setPlatformName(platformName);
//        options.setAutomationName("UiAutomator2");
//        options.setDeviceName("Android Emulator");
//        options.setUdid("emulator-5554");
////        options.setAppPackage("com.google.android.apps.maps");
////        options.setAppActivity("com.google.android.maps.MapsActivity");
////        options.setUnlockType("pattern");
////        options.setUnlockKey("1111");
//
//
//// Use EITHER app OR appPackage (not both)
//        options.setApp("C:\\Users\\Lenovo\\IdeaProjects\\FirstAppiumProjectMaven\\src\\main\\resources\\ApiDemos-debug.apk");
//
//        options.setNewCommandTimeout(Duration.ofSeconds(300));
//
////    AndroidDriver driver = new AndroidDriver(
////            new URL("http://127.0.0.1:4723"),
////            options
////    );
//
////        System.out.println("Session Created: "+driver.getSessionId());
//  return new   AndroidDriver(new URL("http://127.0.0.1:4723"), options);
//}
//}

// before this was use for emulator


public class CreateDriverSession {

    public static AppiumDriver initializeDriver(String platformName) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(platformName);
        options.setAutomationName("UiAutomator2");
        options.setUdid("7b583adf");

        options.setAppPackage("io.appium.android.apis");
        options.setAppActivity("io.appium.android.apis.ApiDemos");

        options.setNoReset(true);
        options.setCapability("appium:shouldTerminateApp", true);
        options.setCapability("appium:forceAppLaunch", true);

        // --- CHROMEDRIVER MANUAL FIX ---
        // 1. Tell Appium exactly where your 145 version is located
        options.setCapability("appium:chromedriverExecutable", "E:\\Automation_Tools\\Chrome\\chromedriver.exe");

        // 2. Bypass the strict version check in case of minor build differences
        options.setCapability("appium:chromedriverArgs", new String[]{"--disable-build-check"});

        // 3. Map the specific version of your phone to this file
        java.util.Map<String, String> mapping = new java.util.HashMap<>();
        mapping.put("145.0.7632", "E:\\Automation_Tools\\Chrome\\chromedriver.exe");
        options.setCapability("appium:chromedriverChromeMapping", mapping);
        // -------------------------------

        options.setCapability("appium:enforceAppiumInstalls", true);
        options.setCapability("appium:appWaitDuration", 30000);

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }
}