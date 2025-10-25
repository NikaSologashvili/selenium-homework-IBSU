package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import steps.DragAndDropSteps;
import steps.DynamicControlsSteps;

public class CommandsTest extends BaseTest {

    private static final String URL_DYNAMIC_CONTROLS = "http://the-internet.herokuapp.com/dynamic_controls";
    private static final String URL_DRAG_DROP = "http://the-internet.herokuapp.com/drag_and_drop";

    @Test
    public void herokuAppButtonsAndInputs() {
        driver.navigate().to(URL_DYNAMIC_CONTROLS);
        DynamicControlsSteps steps = new DynamicControlsSteps(driver);

        steps.clickEnableButton();
        steps.waitForMessage(10);

        Assert.assertEquals(steps.getMessageText(), "It's enabled!");
        Assert.assertTrue(steps.isInputEnabled());
        Assert.assertEquals(steps.getButtonText(), "Disable");

        steps.typeInInput("Bootcamp");
        steps.clearInput();
    }

    @Test
    public void coordinatesTest() {
        driver.navigate().to(URL_DRAG_DROP);
        DragAndDropSteps steps = new DragAndDropSteps(driver);

        int yA = steps.getColumnAY();
        int yB = steps.getColumnBY();

        Assert.assertEquals(yA, yB, "Not Equal");
    }
}
