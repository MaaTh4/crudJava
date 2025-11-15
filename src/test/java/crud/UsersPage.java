package crud;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UsersPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String base;

    public UsersPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.base = baseUrl;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- OPEN PAGE ----------------------------------------------------------

    public void open() {
        driver.get(base);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnNew")));
    }

    // --- NEW USER ------------------------------------------------------------

    public void clickNew() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("btnNew"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("saveBtn")));
    }

    public void fillForm(String name, String email, Integer age) {
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameInput")));
        nameInput.clear();
        nameInput.sendKeys(name);

        WebElement emailInput = driver.findElement(By.id("emailInput"));
        emailInput.clear();
        emailInput.sendKeys(email);

        WebElement ageInput = driver.findElement(By.id("ageInput"));
        ageInput.clear();
        if (age != null) {
            ageInput.sendKeys(age.toString());
        }
    }

    public void save() {
        driver.findElement(By.id("saveBtn")).click();

        // modal fecha
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("saveBtn")));

        // tabela atualiza
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#usersTable tbody")));
    }

    // --- TABLE CHECK ---------------------------------------------------------

    public boolean tableContains(String text) {
        WebElement tbody = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#usersTable tbody"))
        );
        return tbody.getText().contains(text);
    }

    // --- EDIT ---------------------------------------------------------------

    public void clickFirstEdit() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn-edit"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("saveBtn")));
    }

    // --- DELETE -------------------------------------------------------------

    public void clickFirstDeleteAndConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn-del"))).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // aguarda tabela atualizar
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#usersTable tbody")));
    }
}
