import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    WebDriver driver;
    //configurations
    @BeforeMethod
    public void setUp() {
        driver= new EdgeDriver();
        driver.navigate().to("https://www.demoblaze.com/index.html");
        driver.manage().window().maximize();

    }
    @Test
    public void ValidLoginTest() {
        Login validLog= new Login(driver);
        validLog.loginTo("Jasminedraz", "123456");
        Assert.assertTrue(validLog.isLoggedIn());
    }
    @Test
    public void LoginTestWithInvalidPassword() {
        Login invalidLog= new Login(driver);
        invalidLog.loginTo("Jasminedraz", "12345");
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(NoAlertPresentException.class)
                .until(d -> d.switchTo().alert().getText().length() > 0);;
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "Wrong password.");
    }
    @Test
    public void LoginTestWithNotExistAccount() {
        Login invalidLog= new Login(driver);
        invalidLog.loginTo("jassss", "1234567");
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(NoAlertPresentException.class)
                .until(d -> d.switchTo().alert().getText().length() > 0);;
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "User does not exist.");
    }


    @AfterMethod
    public void tearDown() {
        driver.quit();
    }



}
