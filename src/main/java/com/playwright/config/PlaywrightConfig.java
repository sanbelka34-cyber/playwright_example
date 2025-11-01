package com.playwright.config;

import com.microsoft.playwright.*;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import jakarta.annotation.PreDestroy;

@Configuration
@Slf4j
@Getter
public class PlaywrightConfig {

    @Value("${playwright.browser:chromium}")
    private String browserType;

    @Value("${playwright.headless:true}")
    private boolean headless;

    @Value("${playwright.timeout:30000}")
    private int timeout;

    @Value("${playwright.baseUrl:https://example.com}")
    private String baseUrl;

    private Playwright playwright;
    private Browser browser;

    @Bean
    @Scope("singleton")
    public Playwright getPlaywright() {
        if (playwright == null) {
            playwright = Playwright.create();
            log.info("Playwright instance created");
        }
        return playwright;
    }

    @Bean
    @Scope("singleton")
    public Browser getBrowser() {
        if (browser == null) {
            BrowserType type = switch (browserType.toLowerCase()) {
                case "firefox" -> getPlaywright().firefox();
                case "webkit" -> getPlaywright().webkit();
                default -> getPlaywright().chromium();
            };
            browser = type.launch(new BrowserType.LaunchOptions().setHeadless(headless));
            log.info("Browser {} launched, headless: {}", browserType, headless);
        }
        return browser;
    }

    @Bean
    @Scope("prototype")
    public BrowserContext getBrowserContext() {
        BrowserContext context = getBrowser().newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080)
        );
        context.setDefaultTimeout(timeout);
        log.info("New browser context created");
        return context;
    }

    @Bean
    @Scope("prototype")
    public Page getPage(BrowserContext context) {
        Page page = context.newPage();
        log.info("New page created");
        return page;
    }

    @PreDestroy
    public void cleanup() {
        if (browser != null) {
            browser.close();
            log.info("Browser closed");
        }
        if (playwright != null) {
            playwright.close();
            log.info("Playwright instance closed");
        }
    }
}

