package io.hawt.tests.features.pageobjects.pages.logs;

import io.hawt.tests.features.pageobjects.pages.HawtioPage;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

/**
 * Represents Logs page.
 */
public class LogsPage extends HawtioPage {
    public static final SelenideElement LEVELS_TOGGLE = $(byId("logs-table-toolbar-level")).shouldBe(visible);
    public static final ElementsCollection LEVELS = $("ul[role=\"listbox\"]").$$("li.pf-v6-c-menu__list-item");
    public static final SelenideElement SEARCH_TYPE_TOGGLE = $("[data-testid=\"attribute-select-toggle\"]").shouldBe(visible);
    public static final ElementsCollection SEARCH_TYPES = $("ul[role=\"menu\"]").$$("li.pf-v6-c-menu__list-item");
    public static final SelenideElement SEARCH_INPUT = $("input[aria-label=\"Search input\"]").shouldBe(visible);

    public LogsPage setLogLevel(String logLevel) {
        // Expand the Levels toggle
        LEVELS_TOGGLE.click();

        SelenideElement menuItem = LEVELS.findBy(exactText(logLevel)).shouldBe(visible);
        menuItem.$("input[type=\"checkbox\"]").shouldBe(enabled).click();

        // Collapse the Levels toggle
        LEVELS_TOGGLE.click();
        return this;
    }

    public LogsPage userSetsSearchTypeAndKeyword(String searchType, String keyword) {
        // Expand the Search type toggle
        SEARCH_TYPE_TOGGLE.click();

        SelenideElement menuItem = SEARCH_TYPES.findBy(exactText(searchType)).shouldBe(visible);
        menuItem.$("button[type=\"button\"]").shouldBe(enabled).click();
        SEARCH_INPUT.shouldBe(visible).setValue(keyword);
        return this;
    }
}
