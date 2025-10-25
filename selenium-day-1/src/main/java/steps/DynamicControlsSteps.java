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

    public DynamicControlsSteps clickEnableButton() {

        driver.findElement(page.buttonEnable).click();
        return this;
    }

    public DynamicControlsSteps waitForMessage(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.textToAssert));

        return this;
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

    public DynamicControlsSteps typeInInput(String text) {
        driver.findElement(page.inputToCheck).sendKeys(text);
        return this;
    }

    public DynamicControlsSteps clearInput() {
        driver.findElement(page.inputToCheck).clear();
        return this;
    }
}
