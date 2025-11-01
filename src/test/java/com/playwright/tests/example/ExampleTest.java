package com.playwright.tests.example;

import com.playwright.base.BaseTest;
import com.playwright.pages.example.ExampleHomePage;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class ExampleTest extends BaseTest {

    private ExampleHomePage exampleHomePage;

    private ExampleHomePage getExampleHomePage() {
        if (exampleHomePage == null) {
            exampleHomePage = new ExampleHomePage(page);
        }
        return exampleHomePage;
    }

    @Test
    @DisplayName("Проверка загрузки главной страницы")
    public void testHomePageLoads() {
        log.info("Starting test: testHomePageLoads");

        // Навигация на страницу
        navigateToPath("/");

        // Проверка загрузки страницы
        waitForPageLoad();
        assertTrue(getExampleHomePage().isPageLoaded(), "Страница должна быть загружена");

        // Дополнительные проверки
        assertTrue(getExampleHomePage().isNavigationMenuVisible(), 
                "Навигационное меню должно быть видно");

        log.info("Test completed successfully");
    }

    @Test
    @DisplayName("Проверка поиска")
    public void testSearchFunctionality() {
        log.info("Starting test: testSearchFunctionality");

        // Открываем страницу
        navigateToPath("/");
        waitForPageLoad();

        // Выполняем поиск
        getExampleHomePage().search("test query");

        // Проверяем результат (адаптируйте под вашу логику)
        // assertNotNull(getExampleHomePage().getSearchResults(), "Результаты поиска должны быть отображены");

        log.info("Test completed successfully");
    }

    @Test
    @DisplayName("Проверка заголовка страницы")
    public void testPageTitle() {
        log.info("Starting test: testPageTitle");

        navigateToPath("/");
        waitForPageLoad();

        String pageHeader = getExampleHomePage().getPageHeader();
        assertNotNull(pageHeader, "Заголовок страницы не должен быть пустым");
        assertFalse(pageHeader.isEmpty(), "Заголовок страницы не должен быть пустым");

        log.info("Page header: {}", pageHeader);
    }
}

