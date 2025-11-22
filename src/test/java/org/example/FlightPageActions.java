package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.example.Utils.waitForPageLoad;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class FlightPageActions {

    private static final Logger log = LoggerFactory.getLogger(FlightPageActions.class);
    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);
    private static final Pattern PRICE_PATTERN = Pattern.compile("USD\\s*\\$([\\d,]+\\.\\d{2})");

    private final WebDriver driver;
    private final FlightPage flightPage;
    private final WebDriverWait wait;


    public FlightPageActions(WebDriver driver, FlightPage flightPage) {
        this.driver = driver;
        this.flightPage = flightPage;
        this.wait = new WebDriverWait(driver, DEFAULT_WAIT);
    }

    public FlightPageActions enterRoute(FlightPage.FlightDestination from, FlightPage.FlightDestination to) {
        clearAndType(flightPage.flightFromField(), from.getCode());
        clearAndType(flightPage.flightToField(), to.getCode());
        return this;
    }

    public FlightPageActions enterDates(LocalDate departingDate, LocalDate returningDate, DateTimeFormatter formatter) {
        clearAndType(flightPage.departingField(), formatter.format(departingDate));
        clearAndType(flightPage.returningField(), formatter.format(returningDate));
        return this;
    }

    public FlightPageActions enterTravelers(int travelerCount) {
        clearAndType(flightPage.travelersField(), String.valueOf(travelerCount));
        return this;
    }

    public FlightPageActions submitSearch() {
        flightPage.searchButton().click();
        Utils.waitForPageLoad(driver);
        wait.until(ExpectedConditions.visibilityOf(flightPage.resultsContainer()));

        return this;
    }

    public WebElement resultsContainer() {
        return flightPage.resultsContainer();
    }

    public FlightPageActions sortBy( String sortBy) {

        Select select = new Select(flightPage.getSortDd());
        select.selectByValue(sortBy);
        Utils.waitForPageLoad(driver);

        if ("asc".equalsIgnoreCase(sortBy)) {
            isAscendingOrder(getUsdResultSummaries());
        } else if ("desc".equalsIgnoreCase(sortBy)) {
            isDescendingOrder(getUsdResultSummaries());
        }

        return this;
    }

    public FlightPageActions sortByAscending() {
         sortBy("asc");
        return this;
    }

    public  FlightPageActions sortByDescending() {
         sortBy("desc");
        return this;
    }


    public List<Integer> getUsdResultSummaries() {
        Pattern usdPattern = Pattern.compile("USD\\s*\\$(\\d+(?:,\\d{3})*)");

        return flightPage.resultRows().stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(text -> !text.isEmpty())
                .flatMap(text -> usdPattern.matcher(text).results()
                        .map(m -> m.group(1)))
                .map(s -> s.replace(",", "")) // quitar comas
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public void isAscendingOrder(List<Integer> priceStrings) {
        List<Integer> sorted = new ArrayList<>(priceStrings);
        Collections.sort(sorted);
        assertEquals(sorted, priceStrings, "The list is not in  ascendant order" + priceStrings);
    }

    public void isDescendingOrder(List<Integer> priceStrings) {
        List<Integer> sorted = new ArrayList<>(priceStrings);
        sorted.sort(Collections.reverseOrder());
        assertEquals(sorted, priceStrings, "The list is not in  descendent order" + priceStrings);
    }

    private void clearAndType(WebElement element, String value) {
        element.sendKeys("");
        element.sendKeys(value);
    }
}