package com.example.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Web Form Test")
public class WebFormTest extends BaseTest {

    private static final String TEST_URL = "https://www.selenium.dev/selenium/web/web-form.html";
    private static final String TEST_INPUT_TEXT = "Selenium CI test";
    private static final String EXPECTED_RESULT_MESSAGE = "Received!";

    @Test
    @DisplayName("Should successfully submit the web form and verify the result message")
    public void testWebFormSubmission() {
        try {
            driver.navigate().to(TEST_URL);

            String pageTitle = driver.getTitle();
            assertEquals("Web form", pageTitle, "Page title should be 'Web form'");

            WebElement textInput = driver.findElement(By.id("my-text-id"));
            textInput.clear();
            textInput.sendKeys(TEST_INPUT_TEXT);

            WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
            submitButton.click();

            wait.until(ExpectedConditions.titleIs("Web form - target page"));

            WebElement resultMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("message"))
            );

            String resultText = resultMessage.getText();
            assertEquals(EXPECTED_RESULT_MESSAGE, resultText,
                    "Result message should display 'Received!' after form submission");

        } catch (Exception e) {
            takeScreenshot("testWebFormSubmission");
            throw e;
        }
    }
}
