package com.uhachinnam.tests;

import com.uhachinnam.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Tests navigation links and page structure across the BlazeDemo site.
 */
public class NavigationTest extends BaseTest {

    @Test(description = "Verify home link navigates back to homepage")
    public void testHomeLinkNavigation() {
        driver.get(BASE_URL + "/index.php");

        // Click home link
        WebElement homeLink = driver.findElement(By.linkText("home"));
        homeLink.click();

        // Verify we're on the home page
        Assert.assertTrue(driver.getCurrentUrl().contains("home") ||
                        driver.getCurrentUrl().contains("blazedemo.com"),
                "Should navigate to home page");
    }

    @Test(description = "Verify destination of the week link works")
    public void testDestinationLink() {
        driver.get(BASE_URL + "/index.php");

        WebElement destLink = driver.findElement(By.linkText("destination of the week! The Beach!"));
        destLink.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("vacation.html"),
                "Should navigate to vacation page");
    }

    @Test(description = "Verify Travel The World header link navigates to homepage")
    public void testBrandLinkNavigation() {
        driver.get(BASE_URL + "/index.php");

        WebElement brandLink = driver.findElement(By.cssSelector(".navbar-brand, a[href='index.php']"));
        String href = brandLink.getAttribute("href");

        Assert.assertTrue(href.contains("index.php"), "Brand link should point to index.php");
    }
}
