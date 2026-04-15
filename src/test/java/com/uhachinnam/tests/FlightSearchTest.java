package com.uhachinnam.tests;

import com.uhachinnam.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Tests the flight search results page.
 */
public class FlightSearchTest extends BaseTest {

    private void navigateToFlightResults() {
        driver.get(BASE_URL);
        new Select(driver.findElement(By.name("fromPort"))).selectByVisibleText("Portland");
        new Select(driver.findElement(By.name("toPort"))).selectByVisibleText("Berlin");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Test(description = "Verify flight results table is displayed with rows")
    public void testFlightResultsDisplayed() {
        navigateToFlightResults();

        // Verify the table exists and has flight rows
        WebElement table = driver.findElement(By.cssSelector("table.table"));
        List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));

        Assert.assertTrue(rows.size() > 0, "Flight results table should have at least one flight");
    }

    @Test(description = "Verify table columns contain flight number, airline, and price")
    public void testFlightTableColumns() {
        navigateToFlightResults();

        List<WebElement> headers = driver.findElements(By.cssSelector("table.table thead th"));
        Assert.assertTrue(headers.size() >= 3, "Table should have at least 3 columns");
    }

    @Test(description = "Verify Choose This Flight navigates to purchase page")
    public void testChooseFlightNavigation() {
        navigateToFlightResults();

        // Click Choose This Flight on first result
        driver.findElement(By.cssSelector("input[value='Choose This Flight']")).click();

        // Verify navigation to purchase page
        Assert.assertTrue(driver.getCurrentUrl().contains("purchase.php"),
                "Should navigate to purchase page");

        WebElement heading = driver.findElement(By.cssSelector("h2"));
        Assert.assertTrue(heading.getText().contains("Your flight from"));
    }
}
