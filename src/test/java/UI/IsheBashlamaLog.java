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

public class IsheBashlamaLog {

    Logger logger = LogManager.getLogger(IsheBashlamaLog.class);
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
        Thread.sleep(500);
        WebElement expeditorAdmin = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space(text())='Expeditor admin']")
        ));
        expeditorAdmin.click();
        Thread.sleep(500);

        WebElement isebaslamalog = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='İşə başlama log']\n")
        ));
        isebaslamalog.click();
        Thread.sleep(1000);

        WebElement qelemIkonu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@title='Dəyiş']\n")));
        qelemIkonu.click();

        Thread.sleep(500);

        WebElement surucuAdinaKlik = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'dx-lookup-field') and not(normalize-space(text())='Elçin Nuriyev')]")));
        surucuAdinaKlik.click();
        Thread.sleep(500);

        WebElement yeniSurucuDaxilEt = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@class='dx-texteditor-input'])[10]\n")));
        yeniSurucuDaxilEt.sendKeys("Cavid Babayev");

        Thread.sleep(500);
        WebElement surucuSec = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'dx-list-item-content') and normalize-space(text())='Cavid Babayev']")));
        surucuSec.click();


        WebElement masinNomresiniSec = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-popup-content > app-start-work-log-edit > dx-form > div > div > div > div:nth-child(2) > div > div > div > div > div > div.dx-lookup-field")));
        masinNomresiniSec.click();

        Thread.sleep(500);
        WebElement masinNomresinidaxilEt = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@class='dx-texteditor-input'])[11]\n")));

        masinNomresinidaxilEt.sendKeys("99KM830");

        WebElement masinNomresineklik = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-item-content dx-list-item-content' and text()='99KM830']\n")));
        masinNomresineklik.click();

        Thread.sleep(500);
        WebElement komekciXanasiniTap = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-popup-content > app-start-work-log-edit > dx-form > div > div > div > div:nth-child(3) > div > div > div > div > div > div.dx-lookup-field")));
        komekciXanasiniTap.click();
        Thread.sleep(500);


        WebElement komekciXanasinaDaxilEt = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-item-content dx-list-item-content' and text()='Rəşad Abbasov']\n")));
        komekciXanasinaDaxilEt.click();

        Thread.sleep(500);
        WebElement rezerv = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > div.dx-overlay-wrapper.dx-popup-wrapper.dx-overlay-modal.dx-overlay-shader > div > div.dx-popup-content > app-start-work-log-edit > dx-form > div > div > div > div:nth-child(4) > div > div > div > div > div.dx-lookup-field-wrapper > div.dx-lookup-field\n")));
        rezerv.click();


        Thread.sleep(500);
        WebElement testiqle = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Təsdiqlə']\n")));
        testiqle.click();

        Thread.sleep(500);
        WebElement yenile = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-button-content' and .//span[text()='Yenilə']]\n")));
        yenile.click();

        WebElement axtarishSurucuAdi = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@class='dx-texteditor-input'])[4]\n")));
        axtarishSurucuAdi.sendKeys("Cavid Babayev");
        Thread.sleep(500);

        WebElement axtarishMashinNomresi = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@class='dx-texteditor-input'])[5]\n")));
        axtarishMashinNomresi.sendKeys("99KM830");
        Thread.sleep(500);

        WebElement axtarishKomekchi = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@class='dx-texteditor-input'])[6]\n")));
        axtarishKomekchi.sendKeys("Rəşad Abbasov");
        Thread.sleep(500);

        WebElement filterButtonu = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > dx-drawer > div > div.dx-drawer-content > dx-scroll-view > div.dx-scrollable-wrapper > div > div > div.dx-scrollview-content > div.content > div > app-start-work-log > dx-data-grid > div > div.dx-datagrid-header-panel > div > div > div.dx-toolbar-after > div:nth-child(1) > div")));
        filterButtonu.click();
        Thread.sleep(500);

        WebElement excelButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dx-button-content' and .//span[text()='Excel']]\n")));
        excelButton.click();


        Thread.sleep(2000);
        WebElement usernameClik = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("body > app-root > app-side-nav-outer-toolbar > app-header > header > dx-toolbar > div > div.dx-toolbar-after > div > div > dx-button > div > app-user-panel > div > div")));
        usernameClik.click();

        Thread.sleep(500);
        WebElement cixisButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Çıxış')]")
        ));
        cixisButton.click();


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
