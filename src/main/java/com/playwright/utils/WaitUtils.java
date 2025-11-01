package com.playwright.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

@Slf4j
public class WaitUtils {

    private static final int DEFAULT_TIMEOUT = 30000;

    /**
     * Ожидает указанное время
     */
    public static void waitFor(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Wait was interrupted", e);
        }
    }

    /**
     * Ожидает указанное количество миллисекунд
     */
    public static void waitForMillis(long milliseconds) {
        waitFor(Duration.ofMillis(milliseconds));
    }

    /**
     * Ожидает указанное количество секунд
     */
    public static void waitForSeconds(long seconds) {
        waitFor(Duration.ofSeconds(seconds));
    }

    /**
     * Ожидает завершения навигации
     */
    public static void waitForNavigation(Page page) {
        waitForNavigation(page, DEFAULT_TIMEOUT);
    }

    /**
     * Ожидает завершения навигации с таймаутом
     */
    public static void waitForNavigation(Page page, int timeout) {
        page.waitForURL("**", new Page.WaitForURLOptions()
                .setWaitUntil(WaitUntilState.NETWORKIDLE)
                .setTimeout(timeout));
    }

    /**
     * Ожидает выполнения JavaScript условия
     */
    public static void waitForCondition(Page page, String condition, int timeout) {
        page.waitForFunction(condition, new Page.WaitForFunctionOptions().setTimeout(timeout));
    }
}

