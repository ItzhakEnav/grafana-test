package extensions;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import utilities.CommonOperations;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;


public class Verifications extends CommonOperations {
    @Step("Verify text in element")
    public static void textInElement(WebElement element, String expectedValue) {
        assertEquals(element.getText(), expectedValue);
    }

    @Step("Verify text with text")
    public static void text(String actualValue, String expectedValue) {
        assertEquals(actualValue, expectedValue);
    }

    @Step("Verify element visually")
    public static void visualElement(WebElement imageElement, String expectedImageName) {
        BufferedImage expectedImage = null;

        try {
            expectedImage = ImageIO.read(new File(getData("ImageRepository") + expectedImageName + ".png"));
        } catch (Exception e) {
            System.out.println("Error reading image file: " + e);
        }

        Screenshot imageScreenShot = new AShot().takeScreenshot(driver, imageElement);
        BufferedImage actualImage = imageScreenShot.getImage();
        imgDiff = new ImageDiffer();
        diff = imgDiff.makeDiff(actualImage, expectedImage);
        assertFalse(diff.hasDiff(), "Images are not the same");
    }
}
