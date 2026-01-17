package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {

    @Before
    public void setup() {
        // setup code
    }

    @After
    public void tearDown() {
        // cleanup
    }


        public static WebDriver driver;

        @Before
        public void setUp() {
            driver = new ChromeDriver();
        }

}
