package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;

public class IntractWithApp {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        Thread.sleep(5000);
//        ( (AndroidDriver) driver).terminateApp("io.appium.android.apis");
//        System.out.println( ( (AndroidDriver) driver).isAppInstalled("io.appium.android.apis"));
//        ( (AndroidDriver) driver).runAppInBackground(Duration.ofSeconds(5));
//        ( (AndroidDriver) driver).terminateApp("io.appium.android.apis");
//        Thread.sleep(5000);
//        ( (AndroidDriver) driver).activateApp("com.android.settings");
//        Thread.sleep(5000);
//        ( (AndroidDriver) driver).terminateApp("com.android.settings");
//        Thread.sleep(5000);
//        ( (AndroidDriver) driver).activateApp("io.appium.android.apis");
//        Thread.sleep(5000);
        System.out.println(  ( (AndroidDriver) driver).queryAppState("io.appium.android.apis"));
                ( (AndroidDriver) driver).terminateApp("io.appium.android.apis");
        Thread.sleep(5000);
        System.out.println(  ( (AndroidDriver) driver).queryAppState("io.appium.android.apis"));


    }
}
