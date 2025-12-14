import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class CheckoutTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.demoblaze.com/index.html");
        Login log = new Login(driver);
        log.loginTo("Jasminedraz", "123456");
        Thread.sleep(3000);
    }

    @Test
    public void testDeleteProduct() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        int totalExpected = checkout.deleteProduct(1);
        Assert.assertTrue(checkout.isProductDeletedSuccessfully(totalExpected) );
    }
    @Test
    public void testPlaceOrder() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("Jasminedraz", "Bosnia", "Sarajevo", "1234567890123456", "12", "2025");
        Assert.assertEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }



    @Test
    public void testPlaceOrderWithEmptyCart() throws InterruptedException {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();;
        Assert.assertTrue(checkout.clickPlaceOrderWhenCartEmpty(),
                "The order form appeared even though the cart was empty!");
    }
    @Test
    public void testPlaceOrderWithoutName() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrderWithoutName( "Bosnia", "Sarajevo", "1234567890123456", "12", "2025");
        String alert =driver.switchTo().alert().getText();
        Assert.assertEquals( alert, "Please fill out Name and Creditcard.");
    }
    @Test
    public void testPlaceOrderWithoutCreditCard() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrderWithoutCredit("Jasminedraz", "Bosnia", "Sarajevo", "12", "2025");
        String alert =driver.switchTo().alert().getText();
        Assert.assertEquals( alert, "Please fill out Name and Creditcard.");
    }
 @Test
    public void testPlaceOrderWithInvalidCreditCard() {
     Checkout checkout = new Checkout(driver);
     checkout.goToCart();
     checkout.placeOrder("Jasmined", "Bosnia", "Sarajevo", "1234", "12", "2025");
     Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
 }
    @Test
    public void testPlaceOrderWIthInvalidName() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("1233", "Bosnia", "Sarajevo", "1234567890123456", "12", "2025");
        Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }
    @Test
    public void testPlaceOrderWIthInvalidCountry() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("Jasmine", "12@22", "Sarajevo", "1234567890123456", "12", "2025");
        Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }
    @Test
    public void testPlaceOrderWIthInvalidCity() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("Jasmine", "Egypt", "726;", "1234567890123456", "12", "2025");
        Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }
    @Test
    public void testPlaceOrderWIthInvalidMonth() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("Jasmine", "Egypt", "Sarajevo", "1234567890123456", "1212", "2025");
        Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }
    @Test
    public void testPlaceOrderWIthInvalidYear() {
        Checkout checkout = new Checkout(driver);
        checkout.goToCart();
        checkout.placeOrder("Jasmine", "Egypt", "Sarajevo", "1234567890123456", "12", "202555");
        Assert.assertNotEquals( checkout.isOrderPlacedSuccessfully(),"Thank you for your purchase!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
