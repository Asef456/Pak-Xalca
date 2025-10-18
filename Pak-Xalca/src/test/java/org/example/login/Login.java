package org.example.login;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class Login {
    Logger logger = LogManager.getLogger(Login.class);
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        logger.info("Browser opened");
    }

    @Test
    public void loginPakXalca() throws InterruptedException {
        driver.get("http://173.212.239.87:9009/");

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("userName")));
        username.sendKeys("Hilal1");

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(2) > div > div > div > dx-text-box > div > div.dx-texteditor-input-container > input")));
        password.sendKeys("1234567");
        logger.info("password duzgundur");

        WebElement visibilityIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(2) > div > div > div > dx-text-box > div > div.dx-texteditor-buttons-container > div > div")));
        visibilityIcon.click();

        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(3) > div > div > div > div > div > span.dx-checkbox-icon")));
        saveButton.click();

        System.out.println(visibilityIcon.isDisplayed());
        System.out.println("save button clicked");

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(4) > div > div > div > div")));
        loginButton.click();
        Thread.sleep(4000);

        WebElement usernameClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > app-header > header > dx-toolbar > div > div.dx-toolbar-after > div > div > dx-button > div > app-user-panel > div > div")));
        usernameClik.click();

        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#dx-8c463b61-a780-c977-9572-4b4766edda63 > div > ul > li > div")));
        logoutButton.click();
    }
    

    @AfterClass
    public void closeBrowser() {
        try {
            Thread.sleep(3000); // Bura WebDriverWait istifadə olunmur çünki sadəcə demo üçün qapanmadan öncə gözləmədir
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (driver != null) {
            driver.close();
            logger.info("Browser closed");
        } else {
            logger.info("Browser not closed");
        }
    }
}
