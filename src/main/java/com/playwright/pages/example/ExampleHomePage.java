package com.playwright.pages.example;

import com.microsoft.playwright.Page;
import com.playwright.pages.BasePage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ExampleHomePage extends BasePage {

    // Локаторы элементов страницы
    private static final String SEARCH_INPUT = "input[name='search']";
    private static final String SEARCH_BUTTON = "button[type='submit']";
    private static final String HEADER = "h1";
    private static final String NAVIGATION_MENU = "nav";

    public ExampleHomePage(Page page) {
        super(page);
    }

    /**
     * Открывает главную страницу
     */
    public ExampleHomePage open() {
        page.navigate("/");
        waitForPageLoad();
        log.info("Example home page opened");
        return this;
    }

    /**
     * Проверяет, что страница загрузилась
     */
    public boolean isPageLoaded() {
        return isElementVisible(HEADER);
    }

    /**
     * Выполняет поиск
     */
    public ExampleHomePage search(String query) {
        fill(SEARCH_INPUT, query);
        click(SEARCH_BUTTON);
        waitForPageLoad();
        log.info("Searched for: {}", query);
        return this;
    }

    /**
     * Получает заголовок страницы
     */
    public String getPageHeader() {
        waitForElementVisible(HEADER);
        return getText(HEADER);
    }

    /**
     * Проверяет наличие навигационного меню
     */
    public boolean isNavigationMenuVisible() {
        return isElementVisible(NAVIGATION_MENU);
    }

    /**
     * Кликает на элемент меню
     */
    public void clickNavigationItem(String itemText) {
        String selector = String.format("nav a:has-text('%s')", itemText);
        clickWhenVisible(selector);
        waitForPageLoad();
    }
}

