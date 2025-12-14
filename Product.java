import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class Product {
    //locators
    By H = By.xpath("//a[normalize-space(text())='Home']");
    private WebDriver driver;
    private final By addToCart = By.xpath("//a[.='Add to cart']");


    public Product(WebDriver driver) {
        this.driver = driver;
    }

    public void goToProduct(String productName) {
        By productLocator = By.xpath("//a[.='" + productName + "']");
        new FluentWait<>(driver).withTimeout(Duration.ofSeconds(50)) .pollingEvery(Duration.ofMillis(100))
                .until(d-> {
                                    try {
                                        WebElement element = d.findElement(productLocator);
                                        new Actions(d).scrollToElement(element).perform();
                                        element.click();
                                        return true;
                                    }
                                    catch (Exception e) {
                                        return false;
                                    }
                                }
                        );
    }



    public void addToCart() {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        driver.findElement(addToCart).click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                });



    }
    public void goToHomePage() {
        driver.findElement(H).click();
    }
}

