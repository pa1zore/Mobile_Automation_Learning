package basic;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.net.MalformedURLException;


public class DifferentWaysToDefiningWebElement {
    @AndroidFindBy (id = "android:id/decor_content_parent") static WebElement checkkr;
    @FindBy (className = "android.widget.TextView") private static WebElement webElement2;
    public DifferentWaysToDefiningWebElement(AppiumDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        DifferentWaysToDefiningWebElement differentWaysToDefiningWebElement = new DifferentWaysToDefiningWebElement(driver);


        System.out.println(webElement2.getText());
        System.out.println("1"+checkkr.getText());
    }
}
