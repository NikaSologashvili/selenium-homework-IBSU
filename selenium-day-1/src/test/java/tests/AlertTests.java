package tests;

import base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.toolsQa.PracticeFormPageSteps;

public class AlertTests extends BaseTest {
    PracticeFormPageSteps practiceFormPageSteps;
    @BeforeMethod
    public void setupTestVariables() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        practiceFormPageSteps = new PracticeFormPageSteps(driver);

    }
    @Test
    public void alertTests() {
        practiceFormPageSteps.goToInputAlert()
                .causeAlert()
                .sendKeysToAlert("Nika","Sologhashvili")
                .assertText("NikaSologhashvili");\

    }
}
