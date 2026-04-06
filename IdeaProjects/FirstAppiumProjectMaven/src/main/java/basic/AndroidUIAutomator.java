package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;

import java.net.MalformedURLException;
import java.util.List;

public class AndroidUIAutomator {

    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        WebElement webElement = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Accessibility\")"));
        // alternative to above is
//        By myelement = AppiumBy.androidUIAutomator()
        System.out.println(webElement.getText());
        // by class name
        List<WebElement> getwithindex= driver.findElements(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\")"));
        System.out.println(getwithindex.get(2).getText());
        // by description
        webElement = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Accessibility\")"));
        System.out.println(webElement.getText());
        // by resourceId
        webElement = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/text1\")"));
        System.out.println(webElement.getText());


    }
}
