package basic;

import com.google.common.collect.ImmutableMap;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class SwipeGesture {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {

        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");

        driver.findElement(AppiumBy.accessibilityId("Views")).click();
     By gallery   =AppiumBy.accessibilityId("Gallery");
     clickAction(driver,gallery);
       By photo = AppiumBy.accessibilityId("1. Photos");
        clickAction(driver,photo);
        Thread.sleep(5000);
        WebElement element = driver.findElement(AppiumBy.xpath("//*[@resource-id=\"io.appium.android.apis:id/gallery\"]/android.widget.ImageView[1]"));

        driver.executeScript("mobile: swipeGesture", ImmutableMap.of("elementId",((RemoteWebElement) element).getId(),"direction","left","percent",0.75));
//        WebElement element = driver.findElement(AppiumBy.id("android:id/list"));

//        driver.executeScript(
//                "mobile: swipeGesture",
//                ImmutableMap.of(
//                        "left", 100,
//                        "top", 300,
//                        "width", 800,
//                        "height", 1200,
//                        "direction", "up",
//                        "percent", 0.75
//                )
//        );


//        driver.executeScript("mobile: swipeGesture",ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"direction","up","percent",0.75));
    }

    public static void clickAction(WebDriver driver, By element){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}
