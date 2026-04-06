package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.time.Duration;

public class Waits {
    public static void main(String[] args) throws MalformedURLException {

        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        By App = AppiumBy.accessibilityId("App");
        By AlertDialogs = AppiumBy.accessibilityId("Alert Dialogs");
        By OkCancel = AppiumBy.accessibilityId("OK Cancel dialog with a message");
        By Okcnf = AppiumBy.id("android:id/button1");
//        driver.findElement(App).click();
//        driver.findElement(App).click();
//        driver.findElement(App).click();
        clickAction(driver,App);
        clickAction(driver,AlertDialogs);
        clickAction(driver,OkCancel);
        clickAction(driver,Okcnf);


    }
    public static void clickAction(WebDriver driver, By  element){
        driver.findElement(element).click();
        System.out.println("click : "+element);
    }
}
