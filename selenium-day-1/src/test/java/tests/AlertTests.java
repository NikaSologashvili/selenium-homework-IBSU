package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.data.Constants;
import steps.toolsQa.PracticeFormPageSteps;

@Owner("Nika Sologashvili")
@Severity(SeverityLevel.CRITICAL)
public class AlertTests extends BaseTest {

    PracticeFormPageSteps practiceFormPageSteps;

    @BeforeMethod
    @Step("Open Alerts test page")
    public void setupTestVariables() {
        driver.get(Constants.URLs.DEMO_URL);
        practiceFormPageSteps = new PracticeFormPageSteps(driver);
    }

    @Test(description = "Verify input alert accepts text and displays it correctly")
    @Description("User enters first and last name into JS input alert and validates output text")
    public void alertTests() {

        Allure.parameter("First Name", "Nika");
        Allure.parameter("Last Name", "Sologhashvili");

        practiceFormPageSteps
                .goToInputAlert()
                .causeAlert()
                .sendKeysToAlert("Nika", "Sologhashvili")
                .assertText("NikaSologhashvili");
    }
}
