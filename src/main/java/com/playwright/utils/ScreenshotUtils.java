package com.playwright.utils;

import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Утилита для работы со скриншотами
 */
@Slf4j
public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "target/screenshots";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Создает директорию для скриншотов, если она не существует
     */
    static {
        FileUtils.createDirectoryIfNotExists(SCREENSHOT_DIR);
    }

    /**
     * Делает скриншот с автоматическим именем на основе времени
     */
    public static String takeScreenshot(Page page, String testName) {
        String timestamp = LocalDateTime.now().format(DATE_FORMATTER);
        String fileName = String.format("%s_%s.png", testName, timestamp);
        String screenshotPath = SCREENSHOT_DIR + "/" + fileName;
        
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
        log.info("Screenshot saved: {}", screenshotPath);
        return screenshotPath;
    }

    /**
     * Делает скриншот с указанным именем файла
     */
    public static String takeScreenshot(Page page, String testName, String fileName) {
        String fullFileName = String.format("%s_%s.png", testName, fileName);
        String screenshotPath = SCREENSHOT_DIR + "/" + fullFileName;
        
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
        log.info("Screenshot saved: {}", screenshotPath);
        return screenshotPath;
    }

    /**
     * Делает скриншот полной страницы (включая скролл)
     */
    public static String takeFullPageScreenshot(Page page, String testName) {
        String timestamp = LocalDateTime.now().format(DATE_FORMATTER);
        String fileName = String.format("%s_full_%s.png", testName, timestamp);
        String screenshotPath = SCREENSHOT_DIR + "/" + fileName;
        
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(screenshotPath))
                .setFullPage(true));
        log.info("Full page screenshot saved: {}", screenshotPath);
        return screenshotPath;
    }
}

