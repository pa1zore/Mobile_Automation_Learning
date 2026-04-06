package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;

import java.net.MalformedURLException;
import java.util.List;

public class AndroidFindElements {
    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        WebElement webElement = driver.findElement(AppiumBy.accessibilityId("Accessibility"));
        System.out.println(webElement.getText());

        List<WebElement> indexbyclass= driver.findElements(AppiumBy.className("android.widget.TextView"));
        System.out.println(indexbyclass.get(2).getText());

        List<WebElement> indexbyId= driver.findElements(AppiumBy.id("android:id/text1"));
        System.out.println(indexbyId.get(1).getText());

        webElement = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Accessibility\"]"));
        System.out.println(webElement.getText());

    }
}
