import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;

import java.sql.Driver;
import java.time.Duration;

public class Checkout {
    WebDriver driver;

    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By cartLink = By.xpath("//a[.='Cart']");
    private final By totalPrice = By.id("totalp");
    private final By placeOrderButton = By.xpath("//button[normalize-space(text())='Place Order']");
    private final By nameInput = By.id("name");
    private final By countryInput = By.id("country");
    private final By cityInput = By.id("city");
    private final By creditCardInput = By.id("card");
    private final By monthInput = By.id("month");
    private final By yearInput = By.id("year");
    private final By purchaseButton = By.xpath("//button[normalize-space(text())='Purchase']");
    private final By thankYouMessage = By.xpath("//h2[normalize-space(text())='Thank you for your purchase!']");


    // methods

    public void goToCart() {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement modal = d.findElement(By.id("logInModal"));
                        return !modal.isDisplayed();
                    } catch (Exception e) {
                        return true;
                    }
                });

        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement cart = d.findElement(cartLink);
                        return cart.isDisplayed() && cart.isEnabled();
                    } catch (Exception e) {
                        return false;
                    }
                });

        driver.findElement(cartLink).click();
    }

    private String waitForTotalValue() {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500));

        return wait.until(d -> {
            try {
                String txt = d.findElement(totalPrice).getText().trim();
                if (!txt.isEmpty() && txt.matches("\\d+")) {
                    return txt;
                }
                return null;
            } catch (Exception e) {
                return null;
            }
        });
    }

    private void waitForTotalToBeVisible() {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(totalPrice).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
    }

    public int returnPriceAndDelete(int index) {
        By priceLocator = By.xpath("(//tr[@class='success'])[" + index + "]/td[3]");
        By deleteLocator = By.xpath("(//a[normalize-space(text())='Delete'])[" + index + "]");

        // Wait until price appears and get it
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500));

        String priceText = wait.until(d -> {
            try {
                String val = d.findElement(priceLocator).getText().trim();
                if (!val.isEmpty()) return val;
                return null;
            } catch (Exception e) {
                return null;
            }
        });

        int priceValue = Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
        driver.findElement(deleteLocator).click();
        return priceValue;
    }

    public int deleteProduct(int index) {
        String totalBeforeText = waitForTotalValue();
        int totalBefore = Integer.parseInt(totalBeforeText);
        int deletedItemPrice = returnPriceAndDelete(index);
        int expectedTotal = totalBefore - deletedItemPrice;
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        String txt = d.findElement(totalPrice).getText().trim();
                        if (!txt.isEmpty() && txt.matches("\\d+")) {
                            int val = Integer.parseInt(txt);
                            return val == expectedTotal;
                        }
                        return false;
                    } catch (Exception e) {
                        return false;
                    }
                });

        return expectedTotal;
    }
    public void placeOrder(String name, String country, String city, String creditCard, String month, String year) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(placeOrderButton).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(placeOrderButton).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(nameInput).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(creditCardInput).sendKeys(creditCard);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement element = d.findElement(purchaseButton);
                        new Actions(d).scrollToElement(element).perform();
                        element.click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                });

    }
    public boolean clickPlaceOrderWhenCartEmpty() throws InterruptedException {
        try {
            new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofMillis(500))
                    .until(d -> {
                        try {
                            WebElement button = d.findElement(placeOrderButton);
                            return button.isDisplayed();
                        } catch (Exception e) {
                            return false;
                        }
                    });
        } catch (Exception e) {
            System.out.println("Place Order button not found in cart page.");
            return true;
        }

        Thread.sleep(1000);
        driver.findElement(placeOrderButton).click();

        Thread.sleep(1000);
        try {
            new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(5))
                    .pollingEvery(Duration.ofMillis(500))
                    .until(d -> {
                        try {
                            return d.findElement(nameInput).isDisplayed();
                        } catch (Exception e) {
                            return false;
                        }
                    });
            return false;
        } catch (Exception e) {
            return true;
        }
    }
    public void placeOrderWithoutName( String country, String city, String creditCard, String month, String year) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(placeOrderButton).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(placeOrderButton).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(nameInput).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(creditCardInput).sendKeys(creditCard);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement element = d.findElement(purchaseButton);
                        new Actions(d).scrollToElement(element).perform();
                        element.click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                });

    }
    public void placeOrderWithoutCredit(String name, String country, String city, String month, String year) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(placeOrderButton).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(placeOrderButton).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(nameInput).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement element = d.findElement(purchaseButton);
                        new Actions(d).scrollToElement(element).perform();
                        element.click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                });

    }
    public void placeOrderWithInvalidCreditNum(String name, String country, String city, String creditCard, String month, String year) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(placeOrderButton).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(placeOrderButton).click();
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        return d.findElement(nameInput).isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(creditCardInput).sendKeys(creditCard);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(d -> {
                    try {
                        WebElement element = d.findElement(purchaseButton);
                        new Actions(d).scrollToElement(element).perform();
                        element.click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                });

    }

    // ASSERTION
    public boolean isProductDeletedSuccessfully(int totalExpected) {
        String actualText = waitForTotalValue();
        int actual = Integer.parseInt(actualText);
        return actual == totalExpected;
    }

    public String isOrderPlacedSuccessfully() {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500));

        wait.until(d -> {
            try {
                return d.findElement(thankYouMessage).isDisplayed();
            } catch (Exception e) {
                return false;
            }
        });

        return driver.findElement(thankYouMessage).getText();
    }

}
