package extensions;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utilities.CommonOperations;

public class UIActions extends CommonOperations {
    @Step("Click on element")
    public static void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @Step("Send text to text-field")
    public static void sendKeys(WebElement element, String value) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(value);
    }

    @Step("Update DropDown field")
    public static void updateDropDown(WebElement element, String value) {
        wait.until(ExpectedConditions.visibilityOf(element));
        new Select(element).selectByVisibleText(value);
    }

    @Step("Mouse over to element and click")
    public static void mouseOverAndClick(WebElement... elements) {
        for (WebElement element : elements) {
            actions.moveToElement(element).build().perform();
        }

        actions.click().build().perform();
    }
}
