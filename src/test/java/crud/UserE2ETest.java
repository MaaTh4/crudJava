package crud;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserE2ETest {
    private WebDriver driver;
    private final String base = "http://localhost:8080/";
    @BeforeAll
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }
    @BeforeEach
    public void setup() {
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new");
        opts.addArguments("--disable-gpu");
        opts.addArguments("--window-size=1200,800");
        driver = new ChromeDriver(opts);
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
    @Test
    public void createListEditDeleteFlow() {
        UsersPage page = new UsersPage(driver, base);
        page.open();
        // create
        page.clickNew();
        page.fillForm("Selenium User", "selenium@example.com", 42);
        page.save();
        assertTrue(page.tableContains("Selenium User"));
        // edit
        page.clickFirstEdit();
        page.fillForm("Selenium User Edited", "selenium@example.com", 43);
        page.save();
        assertTrue(page.tableContains("Selenium User Edited"));
        // delete
        page.clickFirstDeleteAndConfirm();
        // small wait + assert removed
        assertFalse(page.tableContains("Selenium User Edited"));
    }
}
