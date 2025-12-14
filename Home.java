import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;

public class Home {

    private WebDriver driver;
    //locators

    //constructors
    public Home(WebDriver driver) {
        this.driver = driver;
    }
    //methods
    /*public Product goToProducts(String productName) {
        WebElement P= driver.findElement(By.xpath("//a[.='"+productName+"']"));
        Actions actions = new Actions(driver);
        actions.scrollToElement(P).perform();
        new FluentWait<>(driver)
               .withTimeout(java.time.Duration.ofSeconds(20))
               .pollingEvery(java.time.Duration.ofMillis(500))
               .until(d -> P.isDisplayed() && P.isEnabled());
        P.click();
        return new Product(driver);
    } */
}
