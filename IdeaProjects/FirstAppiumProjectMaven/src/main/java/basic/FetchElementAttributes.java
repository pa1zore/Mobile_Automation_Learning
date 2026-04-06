package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.net.MalformedURLException;

public class FetchElementAttributes {
    public static void main(String[] args) throws MalformedURLException {

        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        By accessibility = AppiumBy.accessibilityId("Accessibility");
        System.out.println("text : "+driver.findElement(accessibility).getText());
        System.out.println("text : "+driver.findElement(accessibility).getAttribute("text"));
        System.out.println("Checked : "+driver.findElement(accessibility).getAttribute("checked"));
        System.out.println("enabled : "+driver.findElement(accessibility).getAttribute("enabled"));
        System.out.println("selected : "+driver.findElement(accessibility).getAttribute("selected"));
        System.out.println("displayed : "+driver.findElement(accessibility).getAttribute("displayed"));
        System.out.println("displayed : "+driver.findElement(accessibility).isDisplayed());
        System.out.println("selected : "+driver.findElement(accessibility).isSelected());
        System.out.println("enabled : "+driver.findElement(accessibility).isEnabled());
    }
}
