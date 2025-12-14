import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest {
    WebDriver driver;

    //configurations
    @BeforeClass
    public void setUp() {
        driver = new EdgeDriver();
        driver.navigate().to("https://www.demoblaze.com/index.html");
        driver.manage().window().maximize();
       Login log = new Login(driver);
        log.loginTo("Jasminedraz", "123456");

    }

    @Test
    public void AddProductToCartTest() {
        Product product = new Product(driver);
        product.goToProduct("Sony vaio i5");
        product.addToCart();
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(NoAlertPresentException.class)
                .until(d -> d.switchTo().alert().getText().length() > 0);
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "Product added.");
        driver.switchTo().alert().accept();
    }
    @Test(dependsOnMethods = {"AddProductToCartTest"})
    public void AddTwoProductsToCartTest() {
        Product product2 = new Product(driver);
        product2.goToHomePage();
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(15))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .until(d -> d.getCurrentUrl().contains("index.html"));

        product2.goToProduct("Iphone 6 32gb");
        product2.addToCart();
        new FluentWait<>(driver)
                .withTimeout(java.time.Duration.ofSeconds(20))
                .pollingEvery(java.time.Duration.ofMillis(500))
                .ignoring(NoAlertPresentException.class)
                .until(d -> d.switchTo().alert().getText().length() > 0);
        String alertText2 = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText2, "Product added.");
        driver.switchTo().alert().accept();

    }



    @AfterClass
    public void tearDown() {
        //driver.quit();
    }
}
