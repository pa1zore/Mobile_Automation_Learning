package webView;

import driverSession.ChromeDriverSession;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class AutomateChromeTesla {

    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = ChromeDriverSession.initializeDriver("Android");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tesla.com");
        //menu click
        driver.findElement(By.xpath("//*[@id=\"tds-site-header\"]/ol/li/button/span")).click();
        System.out.println("menu clicked");
        // vehicle click
        driver.findElement(By.xpath("//*[@id=\"dx-nav-item--vehicles\"]/span")).click();
        System.out.println("vehicle clicked");
        // click on car

        driver.findElement(By.xpath("//*[@id=\"mega-menu\"]/div/dialog/div[2]/div/div[1]/div[4]/div[1]/a/img")).click();
        System.out.println("car clicked");
        //click on order button
        driver.findElement(By.xpath("(//a[contains(@href, '/modelx/') and @role='button'])[1]")).click();
        System.out.println("order clicked");
        //click on order now
        driver.findElement(By.xpath("//*[@id=\"footer\"]/div/div/div/button")).click();
        System.out.println("order now clicked");
        // ID not supported need to give css or xpath only
        By postalCodeLocator = By.xpath("//*[@id='postalCode']");

// 2. Use a wait that ignores Stale exceptions
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(postalCodeLocator));

// 3. Re-find and SendKeys in one go
        driver.findElement(postalCodeLocator).sendKeys("400001");
        System.out.println("postal code clicked");



    }
}
