package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class ElementBasicActions {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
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

        driver.findElement(edittext).sendKeys("my text");
        Thread.sleep(3000);
        driver.findElement(edittext).clear();
    }
}
