package UI;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;


public class EkspeditorHesabati {



    Logger logger = LogManager.getLogger(EkspeditorHesabati.class);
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
        Thread.sleep(500);

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(2) > div > div > div > dx-text-box > div > div.dx-texteditor-input-container > input")));
        password.sendKeys("1234567");
        logger.info("password duzgundur");
        Thread.sleep(500);

        WebElement visibilityIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(2) > div > div > div > dx-text-box > div > div.dx-texteditor-buttons-container > div > div")));
        visibilityIcon.click();
        Thread.sleep(500);

        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(3) > div > div > div > div > div > span.dx-checkbox-icon")));
        saveButton.click();
        Thread.sleep(500);

        System.out.println(visibilityIcon.isDisplayed());

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(4) > div > div > div > div")));
        loginButton.click();

        WebElement expeditorAdmin = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space(text())='Expeditor admin']")
        ));
        expeditorAdmin.click();
        Thread.sleep(500);

        WebElement ekspeditorHesbati = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-item-content dx-treeview-item-content']//span[normalize-space()='Ekspeditor hesabatı']")
        ));
        ekspeditorHesbati.click();
        Thread.sleep(500);

        WebElement yeniButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-button-content']//span[normalize-space()='Yeni']")));
        yeniButton.click();


        WebElement dropdownIcon = driver.findElement(By.xpath("//input[contains(@id,'_driverId') and contains(@class,'dx-texteditor-input')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownIcon);
        Thread.sleep(500);


        WebElement ekspeditorDaxilEt = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'dx-list-item-content') and text()='Xeqani Seferov']")
        ));

        ekspeditorDaxilEt.click();
        Thread.sleep(500);
        WebElement metnDaxili = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@id,'_reportText') and contains(@class,'dx-texteditor-input')]")));
        metnDaxili.sendKeys("Test");
        Thread.sleep(500);

        WebElement tesdiqleKlik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-datagrid-edit-popup.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-toolbar.dx-widget.dx-visibility-change-handler.dx-collection.dx-popup-bottom > div > div.dx-toolbar-after > div:nth-child(1) > div > div > div")));
        tesdiqleKlik.click();


        WebElement yenile = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-expeditors-report-settings > dx-data-grid > div.dx-datagrid.dx-gridbase-container.dx-datagrid-borders > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-before > div:nth-child(3) > div > div > div")));
        yenile.click();
        Thread.sleep(1000);


        WebElement ilkSetireKlik = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//td[contains(.,'Xeqani Seferov')]")));
        ilkSetireKlik.click();


        WebElement deyis = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-button-content' and .//span[text()='Dəyiş']]")
        ));
        deyis.click();

        WebElement metnDeyis = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@id,'_reportText') and contains(@class,'dx-texteditor-input')]")));
        metnDeyis.clear();
        Thread.sleep(500);
        metnDeyis.sendKeys("Məlumat deyişdirildi");
        Thread.sleep(1000);
        WebElement tesdiqle = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-button-content']//span[text()='Təsdiqlə']\n")));
        tesdiqle.click();


        WebElement excelClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-expeditors-report-settings > dx-data-grid > div.dx-datagrid.dx-gridbase-container.dx-datagrid-borders > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-after > div:nth-child(2) > div > div > div")));
        excelClik.click();


        Thread.sleep(2000);
        WebElement usernameClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > app-header > header > dx-toolbar > div > div.dx-toolbar-after > div > div > dx-button > div > app-user-panel > div > div")));
        usernameClik.click();


        WebElement cixisButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Çıxış')]")
        ));
        cixisButton.click();

    }

    @AfterClass
    public void closeBrowser() {
        try {
            Thread.sleep(3000);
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
