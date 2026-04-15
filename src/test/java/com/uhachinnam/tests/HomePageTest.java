package com.uhachinnam.tests;

import com.uhachinnam.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests the homepage of BlazeDemo including navigation, form elements, and flight search.
 */
public class HomePageTest extends BaseTest {

    @Test(description = "Verify homepage title and heading")
    public void testHomePageTitle() {
        driver.get(BASE_URL);
        Assert.assertEquals(driver.getTitle().trim(), "BlazeDemo");

        WebElement heading = driver.findElement(By.cssSelector("h1"));
        Assert.assertTrue(heading.getText().contains("Welcome to the Simple Travel Agency!"));
    }

    @Test(description = "Verify departure and destination dropdowns exist with options")
    public void testDropdownsExist() {
        driver.get(BASE_URL);

        Select departureSelect = new Select(driver.findElement(By.name("fromPort")));
        Select destinationSelect = new Select(driver.findElement(By.name("toPort")));

        // Verify dropdowns have options
        Assert.assertTrue(departureSelect.getOptions().size() > 1, "Departure dropdown should have cities");
        Assert.assertTrue(destinationSelect.getOptions().size() > 1, "Destination dropdown should have cities");
    }

    @Test(description = "Verify Find Flights button navigates to results page")
    public void testFindFlights() {
        driver.get(BASE_URL);

        // Select departure and destination
        Select departure = new Select(driver.findElement(By.name("fromPort")));
        departure.selectByVisibleText("Portland");

        Select destination = new Select(driver.findElement(By.name("toPort")));
        destination.selectByVisibleText("Berlin");

        // Click Find Flights
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Verify we're on the results page
        Assert.assertTrue(driver.getCurrentUrl().contains("reserve.php"),
                "Should navigate to reserve/results page");

        WebElement heading = driver.findElement(By.cssSelector("h3"));
        Assert.assertTrue(heading.getText().contains("Flights from Portland to Berlin"));
    }
}
