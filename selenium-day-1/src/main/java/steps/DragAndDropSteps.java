package steps;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pages.DragAndDropPage;

public class DragAndDropSteps {

    private final WebDriver driver;
    private final DragAndDropPage page;

    public DragAndDropSteps(WebDriver driver) {
        this.driver = driver;
        this.page = new DragAndDropPage();
    }

    @Step("Get Y coordinate of column {columnName}")
    public int getColumnAY(String columnName) {

        if ("A".equalsIgnoreCase(columnName)) {
            return driver.findElement(page.columnA)
                    .getLocation()
                    .getY();
        }

        if ("B".equalsIgnoreCase(columnName)) {
            return driver.findElement(page.columnB)
                    .getLocation()
                    .getY();
        }

        throw new IllegalArgumentException(
                "Unsupported column name: " + columnName
        );
    }
}
