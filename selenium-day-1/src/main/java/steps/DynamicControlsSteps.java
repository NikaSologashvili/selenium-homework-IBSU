package steps;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.DynamicControlsPage;

import java.time.Duration;

public class DynamicControlsSteps {

    private final WebDriver driver;
    private final DynamicControlsPage page;

    public DynamicControlsSteps(WebDriver driver) {
        this.driver = driver;
        this.page = new DynamicControlsPage();
    }

    @Step("Click Enable/Disable button")
    public DynamicControlsSteps clickEnableButton() {
        driver.findElement(page.buttonEnable).click();
        return this;
    }

    @Step("Wait up to {seconds} seconds for status message to appear")
    public DynamicControlsSteps waitForMessage(int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.textToAssert));
        return this;
    }

    @Step("Get status message text")
    public String getMessageText() {
        return driver.findElement(page.textToAssert).getText();
    }

    @Step("Check if input field is enabled")
    public boolean isInputEnabled() {
        return driver.findElement(page.inputToCheck).isEnabled();
    }

    @Step("Get Enable/Disable button text")
    public String getButtonText() {
        return driver.findElement(page.buttonEnable).getText();
    }

    @Step("Type text into input field: {text}")
    public DynamicControlsSteps typeInInput(String text) {
        driver.findElement(page.inputToCheck).sendKeys(text);
        return this;
    }

    @Step("Clear input field")
    public DynamicControlsSteps clearInput() {
        driver.findElement(page.inputToCheck).clear();
        return this;
    }
}
