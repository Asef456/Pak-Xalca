package UI;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;


public class Ishe_bashlama_melumatlari {


    Logger logger = LogManager.getLogger(Ishe_bashlama_melumatlari.class);
    WebDriver driver;
    WebDriverWait wait;


    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        logger.info("Browser opened");
    }

    // Random ad generator
    private String generateRandomName(int length) {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder name = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            name.append(letters.charAt(random.nextInt(letters.length())));
        }
        return name.toString();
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

        System.out.println(visibilityIcon.isDisplayed());

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-single-card > div > dx-scroll-view > div.dx-scrollable-wrapper > div > div.dx-scrollable-content > div.dx-scrollview-content > div > app-login > form > dx-form > div > div > div > div:nth-child(4) > div > div > div > div")));
        loginButton.click();
        Thread.sleep(500);
        WebElement expeditorAdmin = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space(text())='Expeditor admin']")
        ));
        expeditorAdmin.click();
        Thread.sleep(500);
        WebElement iseBaslamaMelumatlari = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space(text())='İşə başlama məlumatları']")));
        iseBaslamaMelumatlari.click();
        Thread.sleep(500);
        WebElement yeniButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-drivers-assistants > dx-data-grid > div > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-before > div:nth-child(1) > div > div > div")));
        yeniButton.click();

        Thread.sleep(500);
        WebElement melumatInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@id,'dx_dx-') and contains(@id,'_name')]")));
        String randomName = generateRandomName(8); // 8 hərfdən ibarət random ad
        melumatInput.sendKeys(randomName);
        logger.info("Random ad yazıldı: " + randomName);
        Thread.sleep(500);
        WebElement tipi = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-datagrid-edit-popup.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-popup-content > div > div > div > div > div > div.dx-layout-manager.dx-widget > div > div > div:nth-child(2) > div > div > div > div > div.dx-dropdowneditor-input-wrapper.dx-selectbox-container > div > div.dx-texteditor-buttons-container > div.dx-button-normal.dx-button-mode-contained.dx-widget.dx-dropdowneditor-button > div")));
        tipi.click();
        Thread.sleep(500);
        WebElement tipiSech = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'dx-item') and contains(@class,'dx-list-item')]/div[contains(@class,'dx-item-content') and contains(@class,'dx-list-item-content')]\n")));
        tipiSech.click();
        Thread.sleep(500);
        WebElement testiqButton = driver.findElement(By.xpath("//span[contains(text(),'Təsdiqlə')]"));
        testiqButton.click();

        WebElement yenileButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-drivers-assistants > dx-data-grid > div.dx-datagrid.dx-gridbase-container.dx-datagrid-borders > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-before > div:nth-child(2) > div > div > div")));
        yenileButton.click();
        Thread.sleep(500);
        WebElement emeliyyatlar = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-drivers-assistants > dx-data-grid > div.dx-datagrid.dx-gridbase-container.dx-datagrid-borders > div.dx-datagrid-rowsview.dx-last-row-border.dx-scrollable.dx-visibility-change-handler.dx-scrollable-both.dx-scrollable-native.dx-scrollable-native-generic > div > div > div > div > table > tbody > tr:nth-child(1) > td.dx-command-edit.dx-command-edit-with-icons")));
        emeliyyatlar.click();
        Thread.sleep(500);
        WebElement melumatYenile = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@id,'dx_dx-') and contains(@id,'_name')]")
        ));

        melumatYenile.clear();
        Thread.sleep(500);
        String randomName2 = generateRandomName(3);
        melumatYenile.sendKeys("Yeni məlumat" + randomName2);
        Thread.sleep(500);
        WebElement tipiKlikle = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-datagrid-edit-popup.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-popup-content > div > div > div > div > div > div.dx-layout-manager.dx-widget > div > div > div:nth-child(2) > div > div > div > div > div.dx-dropdowneditor-input-wrapper.dx-selectbox-container > div > div.dx-texteditor-buttons-container > div.dx-button-normal.dx-button-mode-contained.dx-widget.dx-dropdowneditor-button > div")));
        tipiKlikle.click();

        WebElement tipiYenile = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-item-content dx-list-item-content' and normalize-space(text())='Maşın nömrəsi']")));
        tipiYenile.click();

        WebElement testiqButton2 = driver.findElement(By.xpath("//span[contains(text(),'Təsdiqlə')]"));
        testiqButton2.click();

        WebElement excelClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-drivers-assistants > dx-data-grid > div.dx-datagrid.dx-gridbase-container.dx-datagrid-borders > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-after > div:nth-child(2) > div > div > div")));
        excelClik.click();

        Thread.sleep(4000);
        WebElement usernameClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > app-header > header > dx-toolbar > div > div.dx-toolbar-after > div > div > dx-button > div > app-user-panel > div > div")));
        usernameClik.click();

        Thread.sleep(500);
        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(text(),'Çıxış') or @aria-label='Çıxış']")));
        logoutButton.click();
    }


    @AfterClass
    public void closeBrowser() {
        try {
            Thread.sleep(4000); // Bura WebDriverWait istifadə olunmur çünki sadəcə demo üçün qapanmadan öncə gözləmədir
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



