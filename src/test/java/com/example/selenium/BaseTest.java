package com.example.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final long EXPLICIT_WAIT_SECONDS = 10;
    private static final String SCREENSHOTS_DIR = "target/screenshots";

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        String ciMode = System.getenv("CI");
        if ("true".equalsIgnoreCase(ciMode)) {
            options.addArguments(
                    "--headless=new",
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                    "--window-size=1920,1080"
            );
        }

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT_SECONDS));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void takeScreenshot(String testMethodName) {
        try {
            File screenshotsDir = new File(SCREENSHOTS_DIR);
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"));
            String filename = String.format("%s-%s.png", testMethodName, timestamp);
            String filePath = Paths.get(SCREENSHOTS_DIR, filename).toString();

            org.openqa.selenium.TakesScreenshot screenshot = (org.openqa.selenium.TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            java.nio.file.Files.copy(srcFile.toPath(), new File(filePath).toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }
}
