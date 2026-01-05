package pages.toolsQa;

import org.openqa.selenium.By;

public class PracticeFormPage {
    public final By firstName = By.xpath("//input[@id='firstName']");
    public final By lastName = By.xpath("//input[@id='lastName']");
    public final By email = By.xpath("//input[@id='userEmail']");
    public final By allCheckboxes = By.xpath("//div[@id='genterWrapper']//label");
    public final  By phoneNumber = By.xpath("//input[@id='userNumber']");
    public final By subject = By.xpath("//input[@id='subjectsInput']");
    public final By address = By.xpath("//textarea[@id='currentAddress']");
    public final By selectState = By.xpath("//div[text()='Select State']");
    public final By option = By.xpath("//div[contains(@id, 'react-select') and contains(@id, 'option')]");
    public final By submitButton = By.xpath("//button[@id='submit']");
    public final By output = By.xpath("//div[@class='modal-body']");
    public final By alert = By.xpath("//div[@id='Textbox']/button");
    public final By alertForInput = By.xpath("//a[@href='#Textbox']");
    public final By outputText = By.xpath("//p[@id='demo1']");
}
