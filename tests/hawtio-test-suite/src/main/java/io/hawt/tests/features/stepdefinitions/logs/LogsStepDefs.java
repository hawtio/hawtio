package io.hawt.tests.features.stepdefinitions.logs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.hawt.tests.features.pageobjects.fragments.Table;
import io.hawt.tests.features.pageobjects.pages.logs.LogsPage;

public class LogsStepDefs {
    private final LogsPage logsPage = new LogsPage();
    private final Table table = new Table();

    @When("^User sets \"([^\"]*)\" log level$")
    public void userSetsLogLevel(String logLevel) {
        logsPage.setLogLevel(logLevel);
    }

    @When("^User sets \"([^\"]*)\" search type and \"([^\"]*)\" keyword$")
    public void userSetsSearchTypeAndKeyword(String searchType, String keyword) {
        logsPage.userSetsSearchTypeAndKeyword(searchType, keyword);
    }

    @Then("^Logs table \"([^\"]*)\" is filtered by \"([^\"]*)\"$")
    public void logsTableIsFiltered(String header, String value) {
        table.checkColumnHasValue(header, value);
    }

    @And("^User clears all filters$")
    public void userClearsAllFilters() {
        table.clearFilter();
    }
}
