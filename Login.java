import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class Login {
    //variables
    private WebDriver driver;
    //locators private final
    private final By login = By.id("login2");
    private final By loginusername = By.id("loginusername");
    private final By loginpassword = By.id("loginpassword");
    private final By loginbutton = By.xpath("//button[.='Log in']");
    private final By logout = By.id("logout2");
    //constructors
    public Login(WebDriver driver) {
        this.driver = driver;
    }
    //methods
    public void loginTo(String username, String password) {
        driver.findElement(login).click();
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.NoSuchElementException.class)
                .until(d -> driver.findElement(loginusername).isDisplayed());
        driver.findElement(loginusername).sendKeys(username);
        driver.findElement(loginpassword).sendKeys(password);
        driver.findElement(loginbutton).click();

    }
    //assertions
    public boolean isLoggedIn() {
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.NoSuchElementException.class)
                .until(d -> driver.findElement(logout).isDisplayed());
        return driver.findElement(logout).isDisplayed();
    }
}
