package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class Keyboard_input {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
//        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement View = driver.findElement(AppiumBy.accessibilityId("Views"));
        By textFiled = AppiumBy.accessibilityId("TextFields");
        By edittext = AppiumBy.id("io.appium.android.apis:id/edit");

//        driver.findElement((By) View).click();
        View.click();

        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().description(\"TextFields\"))"
        ));
        driver.findElement(textFiled).click();
//        WebElement input = driver.findElement(textFiled);
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(edittext)
        );

        driver.findElement(edittext).click();
        Thread.sleep(3000);
        System.out.println(((AndroidDriver) driver).isKeyboardShown());
        ((AndroidDriver) driver).pressKey(new KeyEvent().withKey(AndroidKey.A));
        ((AndroidDriver) driver).pressKey(new KeyEvent().withKey(AndroidKey.HOME));
//        ((AndroidDriver) driver).pressKey(new KeyEvent().withKey(AndroidKey.C));
        Thread.sleep(3000);
//        ((AndroidDriver) driver).hideKeyboard();
        ((AndroidDriver) driver).pressKey(new KeyEvent().withKey(AndroidKey.CALENDAR));
        Thread.sleep(3000);
    }
}
