package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FlightPage {

    @FindBy(id = "flight-from")
    private WebElement flightFrom;

    @FindBy(id = "flight-to")
    private WebElement flightTo;

    @FindBy(id = "departing")
    private WebElement departing;

    @FindBy(id = "returning")
    private WebElement returning;

    @FindBy(id = "travelers")
    private WebElement travelers;

    @FindBy(css = "form button.btn-primary.button-ns")
    private WebElement searchButton;

    @FindBy(id = "results")
    private WebElement resultsRoot;

    @FindBy(id = "sort")
    private WebElement sortDd;

    @FindBy(css = "#results > .row.flight-card")
    private List<WebElement> resultRows;

    @FindBy(css = "#results span.price")
    private List<WebElement> usdPriceCells;

    public FlightPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public enum FlightDestination {
        MERIDA("merica", "Merida"),
        SAN_LUIS_POTOSI("slp", "San Luis Potosi"),
        CDMX("cdmx", "CDMX"),
        CHIHUAHUA("cuu", "Chihuahua"),
        HERMOSILLO("hmu", "Hermosillo"),
        LA_HABANA("hav", "La Habana");

        private final String code;
        private final String displayName; 

        FlightDestination(String code, String displayName) {
            this.code = code;
            this.displayName = displayName;
        }

        public String getCode() {
            return code;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    WebElement flightFromField() {
        return flightFrom;
    }

    WebElement flightToField() {
        return flightTo;
    }

    WebElement departingField() {
        return departing;
    }

    WebElement returningField() {
        return returning;
    }

    WebElement travelersField() {
        return travelers;
    }

    WebElement searchButton() {
        return searchButton;
    }

    WebElement resultsContainer() {
        return resultsRoot;
    }

    WebElement getSortDd(){
        return sortDd;
    }
    List<WebElement> resultRows() {
        return resultRows;
    }

    List<WebElement> usdPriceCells() {
        return usdPriceCells;
    }

}