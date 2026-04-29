package base;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.apache.logging.log4j.Logger;

import utils.configreader;

public class BaseTest {

    protected WebDriver driver;
    public static Logger log = LogManager.getLogger(BaseTest.class);


    @BeforeMethod
    public void setup() {

        String browser = configreader.get("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (configreader.get("headless").equalsIgnoreCase("true")) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        driver.get(configreader.get("url"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}