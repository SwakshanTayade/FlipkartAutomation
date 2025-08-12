package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import baseclass.Libraryclass;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    // Capture screenshot on failure
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            WebDriver driver = Libraryclass.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                // Embed screenshot in the report (Cucumber Pretty/HTML report)
                scenario.attach(screenshot, "image/png", "Screenshot on Failure");

                // Save screenshot to a file in the 'screenshots' directory
                saveScreenshotToFile(scenario, driver);
            }
        }
        // Ensure driver is quit after each scenario, regardless of pass/fail
        Libraryclass.quitDriver();
    } 

    private void saveScreenshotToFile(Scenario scenario, WebDriver driver) {
        try {
            // Create screenshots directory if it doesn't exist
            Path screenshotDir = Paths.get("src", "test","resources","screenshots");
            if (!Files.exists(screenshotDir)) {
                Files.createDirectories(screenshotDir);
            }

            // Generate a unique filename
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
            String fileName = scenario.getName().replaceAll(" ", "_") + "_" + timestamp + ".png";
            Path destination = screenshotDir.resolve(fileName);

            // Take screenshot and save
            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(scrFile.toPath(), destination);

            System.out.println("Screenshot saved to: " + destination.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }


}