package pages;

import org.openqa.selenium.By;

public class DynamicControlsPage {

    public final By buttonEnable = By.xpath("//form[@id='input-example']/button");
    public final By inputToCheck = By.xpath("//form[@id='input-example']/input");
    public final By textToAssert = By.id("message");
}
