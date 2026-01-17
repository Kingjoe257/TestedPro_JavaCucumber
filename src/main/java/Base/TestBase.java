package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class TestBase {

    public static Properties CONFIG = null;
    public static WebDriver driver = null;

    public void initialize() throws IOException {

        if (driver == null) {

            // Load config.properties
            CONFIG = new Properties();
            FileInputStream fn = new FileInputStream(
                    System.getProperty("user.dir") + "/src/main/java/config/config.properties"
            );
            CONFIG.load(fn);

            String browserName = CONFIG.getProperty("browser").toLowerCase().trim();

            // ----------------------------
            // Browser initialization
            // ----------------------------

            if (browserName.equals("chrome")) {

                System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

                driver = new ChromeDriver();

            } else if (browserName.equals("firefox")) {

                System.setProperty("webdriver.gecko.driver",
                        System.getProperty("user.dir") + "/drivers/geckodriver.exe");
                driver = new FirefoxDriver();

            } else if (browserName.equals("safari")) {

                // SafariDriver works only in macOS
                driver = new SafariDriver();

            } else {
                throw new RuntimeException("Browser not supported: " + browserName);
            }

            // Browser Settings
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        }
    }
}
