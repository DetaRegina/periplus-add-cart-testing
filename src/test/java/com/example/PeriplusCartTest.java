package com.example;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class PeriplusCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.periplus.com/");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));   
    }

    @Test
    public void addCartTest() {
        //Access Login Page
        driver.findElement(By.id("nav-signin-text"))
            .click();
        wait.until(ExpectedConditions.urlToBe("https://www.periplus.com/account/Login"));
        //Input email & Password
        driver.findElement(By.name("email"))
            .sendKeys("detabackup.ub@gmail.com");
        driver.findElement(By.id("ps"))
            .sendKeys("Cempluk11.");
        driver.findElement(By.id("button-login"))
            .click();
        //Back to Homepage after login
        wait.until(ExpectedConditions.urlToBe("https://www.periplus.com/account/Your-Account"));
        //Search book
        driver.findElement(By.id("filter_name_desktop"))
            .sendKeys("Let them theory");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader"))); //wait the loading remove
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        // Open the book detail
        List<WebElement>bookCardList = driver.findElements(By.className("single-product"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
        bookCardList.get(0).click();
        wait.until(ExpectedConditions.urlContains("/p/"));
        // Add book to Cart
        WebElement addCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-add-to-cart")));
        addCartBtn.click();
        // Ensure the notification modal is displayed
        WebElement notificationModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Notification-Modal")));
        Assert.assertTrue(notificationModal.isDisplayed());
        // Ensure the notification message
        String notifMessage = notificationModal.getText();
        Assert.assertTrue(notifMessage.contains("Success add to cart"));
        // Check the cart item number
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("Notification-Modal")));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("cart_total"), "1"));
        // WebElement cardNumber = driver.findElement(By.id("cart_total"));
        String itemNumber = driver.findElement(By.id("cart_total")).getText();
        Assert.assertTrue(itemNumber.contains("1"), "ERROR:The number is not updated");
        // Check the added item in the Cart page
        driver.findElement(By.id("show-your-cart"))
            .click();
        wait.until(ExpectedConditions.urlToBe("https://www.periplus.com/checkout/cart"));
        WebElement cartItem = driver.findElement(By.cssSelector(".row.row-cart-product"));
        Assert.assertTrue(cartItem.isDisplayed()); 
    }

    @AfterTest
    public void quitSystem(){
        driver.quit();
    }
}
