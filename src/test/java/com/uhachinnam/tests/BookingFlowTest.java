package com.uhachinnam.tests;

import com.uhachinnam.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests the full end-to-end flight booking workflow from homepage to confirmation.
 */
public class BookingFlowTest extends BaseTest {

    private void navigateToPurchasePage() {
        driver.get(BASE_URL);

        // Select cities
        new Select(driver.findElement(By.name("fromPort"))).selectByVisibleText("Portland");
        new Select(driver.findElement(By.name("toPort"))).selectByVisibleText("Berlin");
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Choose first flight
        driver.findElement(By.cssSelector("input[value='Choose This Flight']")).click();
    }

    @Test(description = "Verify purchase form fields exist")
    public void testPurchaseFormFields() {
        navigateToPurchasePage();

        // Verify all form fields exist
        Assert.assertTrue(driver.findElement(By.id("inputName")).isDisplayed(), "Name field should be visible");
        Assert.assertTrue(driver.findElement(By.id("address")).isDisplayed(), "Address field should be visible");
        Assert.assertTrue(driver.findElement(By.id("city")).isDisplayed(), "City field should be visible");
        Assert.assertTrue(driver.findElement(By.id("state")).isDisplayed(), "State field should be visible");
        Assert.assertTrue(driver.findElement(By.id("zipCode")).isDisplayed(), "Zip code field should be visible");
        Assert.assertTrue(driver.findElement(By.id("cardType")).isDisplayed(), "Card type dropdown should be visible");
        Assert.assertTrue(driver.findElement(By.id("creditCardNumber")).isDisplayed(), "Card number field should be visible");
        Assert.assertTrue(driver.findElement(By.id("creditCardMonth")).isDisplayed(), "Card month field should be visible");
        Assert.assertTrue(driver.findElement(By.id("creditCardYear")).isDisplayed(), "Card year field should be visible");
        Assert.assertTrue(driver.findElement(By.id("nameOnCard")).isDisplayed(), "Name on card field should be visible");
    }

    @Test(description = "Complete end-to-end booking and verify confirmation")
    public void testCompleteBooking() {
        navigateToPurchasePage();

        // Fill in passenger details
        WebElement nameField = driver.findElement(By.id("inputName"));
        nameField.clear();
        nameField.sendKeys("Uha Chinnam");

        driver.findElement(By.id("address")).sendKeys("123 Test Street");
        driver.findElement(By.id("city")).sendKeys("New York");
        driver.findElement(By.id("state")).sendKeys("NY");
        driver.findElement(By.id("zipCode")).sendKeys("10001");

        // Select card type
        new Select(driver.findElement(By.id("cardType"))).selectByVisibleText("Visa");

        driver.findElement(By.id("creditCardNumber")).sendKeys("4111111111111111");
        driver.findElement(By.id("creditCardMonth")).sendKeys("12");
        driver.findElement(By.id("creditCardYear")).sendKeys("2027");
        driver.findElement(By.id("nameOnCard")).sendKeys("Uha Chinnam");

        // Submit purchase
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Verify confirmation page
        Assert.assertTrue(driver.getCurrentUrl().contains("confirmation.php"),
                "Should navigate to confirmation page");

        WebElement heading = driver.findElement(By.cssSelector("h1"));
        Assert.assertTrue(heading.getText().contains("Thank you for your purchase today!"));

        // Verify confirmation ID exists
        WebElement confirmationTable = driver.findElement(By.cssSelector("table.table"));
        Assert.assertTrue(confirmationTable.isDisplayed(), "Confirmation details table should be visible");
    }
}
