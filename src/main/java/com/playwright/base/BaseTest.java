package com.playwright.base;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.playwright.config.PlaywrightConfig;
import com.playwright.config.SpringTestConfig;
import com.playwright.extensions.TestExecutionExtension;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.nio.file.Paths;

@Slf4j
@SpringJUnitConfig(classes = SpringTestConfig.class)
@ExtendWith(TestExecutionExtension.class)
@Getter
public abstract class BaseTest {

    @Autowired
    protected PlaywrightConfig playwrightConfig;

    @Autowired
    protected BrowserContext browserContext;

    @Autowired
    protected Page page;

    @BeforeEach
    public void setUp() {
        log.info("Setting up test: {}", this.getClass().getSimpleName());
        // Можно добавить общую логику инициализации
    }

    @AfterEach
    public void tearDown() {
        log.info("Tearing down test: {}", this.getClass().getSimpleName());
        if (page != null && !page.isClosed()) {
            page.close();
        }
        if (browserContext != null) {
            browserContext.close();
        }
    }

    /**
     * Делает скриншот и сохраняет его
     */
    protected void takeScreenshot(String fileName) {
        String screenshotPath = "target/screenshots/" + fileName + ".png";
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
        log.info("Screenshot saved: {}", screenshotPath);
    }

    /**
     * Переходит на указанный URL
     */
    protected void navigateTo(String url) {
        page.navigate(url);
        log.info("Navigated to: {}", url);
    }

    /**
     * Переходит на базовый URL + путь
     */
    protected void navigateToPath(String path) {
        String fullUrl = playwrightConfig.getBaseUrl() + path;
        navigateTo(fullUrl);
    }

    /**
     * Ожидает загрузки страницы
     */
    protected void waitForPageLoad() {
        page.waitForLoadState();
        log.info("Page load completed");
    }
}

