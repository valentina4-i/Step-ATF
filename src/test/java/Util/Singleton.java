package Util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import stepDefinition.AbstractStepDef;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import static Util.AbstractLocations.SET_PROPERTY_CHROME;

public class Singleton extends AbstractStepDef {
    private static WebDriver driver = null;
    private static Properties prop;

    public static WebDriver getDriver() {
        if (driver == null) {
            try {
                prop = new Properties();

                FileInputStream fis = new FileInputStream("src/test/resources/data.properties");
                prop.load(fis);

                String driverPath = prop.getProperty("chromeDriver");
                System.setProperty("webdriver.chrome.driver", driverPath);

                driver = new ChromeDriver();
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to load data.properties");
            }
        }
        return driver;
    }

    public static void closeDriver() {
        if (driver != null) {
            driver.close();
            driver.quit();
        }
    }
}
