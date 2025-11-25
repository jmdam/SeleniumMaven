package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class Utils {

    private static final Logger log = LoggerFactory.getLogger(Utils.class);

    public static String resolveFlightsPageUrl() {
        Path flightsPage = Paths.get("src/main/resources/site/flights.html")
                .toAbsolutePath()
                .normalize();

        File file = flightsPage.toFile();

        if (!file.exists()) {
            log.error("Flights page not found at: {}", flightsPage);
            throw new IllegalStateException(
                    "flights.html not found at: " + flightsPage +
                            ". Make sure the file exists in src/main/resources/site/");
        }

        String url = flightsPage.toUri().toString();
        log.info("Resolved flights page URL: {}", url);

        return url;
    }

    public static void waitForPageLoad(WebDriver driver) {
        waitForPageLoad(driver, Duration.ofSeconds(30));
    }

    public static void waitForPageLoad(WebDriver driver, Duration timeout) {
        log.debug("Waiting for page to load...");

        new WebDriverWait(driver, timeout).until(d -> {
            String readyState = ((JavascriptExecutor) d)
                    .executeScript("return document.readyState")
                    .toString();
            return "complete".equals(readyState);
        });

        log.debug("Page loaded successfully");
    }


    public static void waitForAjaxComplete(WebDriver driver) {
        waitForAjaxComplete(driver, Duration.ofSeconds(10));
    }

    public static void waitForAjaxComplete(WebDriver driver, Duration timeout) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        Boolean jQueryPresent = (Boolean) js.executeScript(
                "return typeof jQuery != 'undefined'");

        if (Boolean.TRUE.equals(jQueryPresent)) {
            log.debug("Waiting for AJAX to complete...");

            new WebDriverWait(driver, timeout).until(d -> {
                Long active = (Long) ((JavascriptExecutor) d)
                        .executeScript("return jQuery.active");
                return active == 0;
            });

            log.debug("AJAX completed");
        } else {
            log.debug("jQuery not present, skipping AJAX wait");
        }
    }

    public static void waitForAnimations(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> ((JavascriptExecutor) d)
                        .executeScript("return document.getAnimations().every(a => a.playState === 'finished');")
                        .equals(true));
    }

    public static Object executeScript(WebDriver driver, String script, Object... args) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return js.executeScript(script, args);
    }

    public static void scrollToElement(WebDriver driver, Object element) {
        executeScript(driver, "arguments[0].scrollIntoView(true);", element);
        waitForAnimations(driver);
    }

    public static void clearAndType(WebElement element, String value) {
        element.sendKeys("");
        element.sendKeys(value);
    }
}