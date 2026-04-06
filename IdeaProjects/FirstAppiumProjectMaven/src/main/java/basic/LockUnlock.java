package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;

public class LockUnlock {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        Thread.sleep(5000);
//        ( (AndroidDriver)driver).lockDevice(Duration.ofSeconds(5));
        System.out.println(  ( (AndroidDriver)driver).isDeviceLocked());
        ( (AndroidDriver)driver).lockDevice();
        System.out.println(  ( (AndroidDriver)driver).isDeviceLocked());
        ( (AndroidDriver)driver).unlockDevice();
        System.out.println(  ( (AndroidDriver)driver).isDeviceLocked());

    }
}
