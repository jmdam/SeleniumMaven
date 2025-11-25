package org.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.example.FlightPage.City;




@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MainPageTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    private WebDriver driver;
    private FlightPageActions flightActions;
    private WebDriverWait wait;

    @BeforeAll
    public void setUp() {
        try {
            driver = new ChromeDriver();
            driver.get(Utils.resolveFlightsPageUrl());
            FlightPage flightPage = new FlightPage(driver);
            flightActions = new FlightPageActions(driver, flightPage);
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

        Utils.waitForPageLoad(driver);

        flightActions.enterRoute(City.MERIDA, City.CDMX)
                .enterDates(departingDate, returningDate, DATE_FORMATTER)
                .enterTravelers(2)
                .submitSearch()
                .sortByAscending()
                .sortByDescending();
    }

}