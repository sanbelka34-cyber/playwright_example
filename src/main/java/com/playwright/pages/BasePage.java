package com.playwright.pages;

import com.microsoft.playwright.Page;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
public abstract class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    /**
     * Ожидает загрузки страницы
     */
    public void waitForPageLoad() {
        page.waitForLoadState();
        log.debug("Page {} loaded", this.getClass().getSimpleName());
    }

    /**
     * Проверяет, что элемент виден на странице
     */
    protected boolean isElementVisible(String selector) {
        try {
            return page.locator(selector).isVisible();
        } catch (Exception e) {
            log.warn("Element {} is not visible", selector);
            return false;
        }
    }

    /**
     * Кликает по элементу с ожиданием
     */
    protected void click(String selector) {
        page.locator(selector).click();
        log.debug("Clicked on element: {}", selector);
    }

    /**
     * Кликает по элементу с ожиданием видимости
     */
    protected void clickWhenVisible(String selector) {
        page.locator(selector).waitFor();
        click(selector);
    }

    /**
     * Вводит текст в элемент
     */
    protected void fill(String selector, String text) {
        page.locator(selector).fill(text);
        log.debug("Filled element {} with text: {}", selector, text);
    }

    /**
     * Получает текст элемента
     */
    protected String getText(String selector) {
        String text = page.locator(selector).textContent();
        log.debug("Got text from element {}: {}", selector, text);
        return text;
    }

    /**
     * Ожидает появления элемента
     */
    protected void waitForElement(String selector) {
        page.locator(selector).waitFor();
        log.debug("Element {} appeared", selector);
    }

    /**
     * Ожидает исчезновения элемента
     */
    protected void waitForElementToDisappear(String selector) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN));
        } catch (Exception e) {
            log.debug("Element {} disappeared or not found", selector);
        }
    }

    /**
     * Проверяет, что элемент существует на странице
     */
    protected boolean isElementPresent(String selector) {
        try {
            return page.locator(selector).count() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Получает URL текущей страницы
     */
    protected String getCurrentUrl() {
        return page.url();
    }

    /**
     * Получает заголовок страницы
     */
    protected String getPageTitle() {
        return page.title();
    }

    /**
     * Скроллит до элемента
     */
    protected void scrollToElement(String selector) {
        page.locator(selector).scrollIntoViewIfNeeded();
        log.debug("Scrolled to element: {}", selector);
    }

    /**
     * Ждет, пока элемент станет видимым
     */
    protected void waitForElementVisible(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions().setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE));
    }
}

