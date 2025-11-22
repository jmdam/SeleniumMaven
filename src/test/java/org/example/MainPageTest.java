package org.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.example.FlightPage.FlightDestination;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MainPageTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    private WebDriver driver;
    private FlightPage flightPage;
    private FlightPageActions flightActions;
    private WebDriverWait wait;

    @BeforeAll
    public void setUp() {
        try {
            driver = new ChromeDriver();
            driver.get(Utils.resolveFlightsPageUrl());
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            flightPage = new FlightPage(driver);
            flightActions = new FlightPageActions(driver,flightPage);
        } catch (Exception e) {
            throw new IllegalStateException("Something failed in the setUp", e);
        }
    }

    @AfterAll
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void userCanSearchFlights() {
        LocalDate departingDate = LocalDate.now();
        LocalDate returningDate = departingDate.plusDays(5);

        wait.until(ExpectedConditions.visibilityOf(flightPage.flightFromField()));

        flightActions.enterRoute(FlightDestination.MERIDA, FlightDestination.CDMX)
                .enterDates(departingDate, returningDate, DATE_FORMATTER)
                .enterTravelers(2)
                .submitSearch()
                .sortByAscending()
                .sortByDescending();
    }

}