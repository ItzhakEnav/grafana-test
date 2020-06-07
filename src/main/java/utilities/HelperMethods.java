package utilities;

import org.openqa.selenium.WebElement;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.coordinates.WebDriverCoordsProvider;

import javax.imageio.ImageIO;
import java.io.File;

public class HelperMethods extends CommonOperations {
    public static void takeElementScreenShot(WebElement imageElement, String imageName) {
        // For Win10
        // imageScreenShot = new AShot().coordsProvider(new WebDriverCoordsProvider().takeScreenshot(driver, imageElement));

        // For Linux, Win7
        imageScreenShot = new AShot().takeScreenshot(driver, imageElement);

        try {
            ImageIO.write(imageScreenShot.getImage(),
                    "png",
                    new File(getData("ImageRepository") +
                            imageName + "_" + getData("GrafanaVersion") + ".png"));
        } catch (Exception e) {
            System.out.println("Error writing image file, see details: " + e);
        }
    }
}
