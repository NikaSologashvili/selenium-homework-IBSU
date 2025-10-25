package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.DynamicControlsPage;

import java.time.Duration;

public class DynamicControlsSteps {

    private WebDriver driver;
    private DynamicControlsPage page;

    public DynamicControlsSteps(WebDriver driver) {
        this.driver = driver;
        this.page = new DynamicControlsPage();
    }

    public void clickEnableButton() {
        driver.findElement(page.buttonEnable).click();
    }

    public void waitForMessage(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.textToAssert));
    }

    public String getMessageText() {

        return driver.findElement(page.textToAssert).getText();
    }

    public boolean isInputEnabled() {

        return driver.findElement(page.inputToCheck).isEnabled();
    }

    public String getButtonText() {

        return driver.findElement(page.buttonEnable).getText();
    }

    public void typeInInput(String text)
    {
        driver.findElement(page.inputToCheck).sendKeys(text);
    }

    public void clearInput() {

        driver.findElement(page.inputToCheck).clear();
    }
}
