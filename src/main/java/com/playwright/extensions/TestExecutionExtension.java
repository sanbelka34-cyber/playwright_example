package com.playwright.extensions;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;

/**
 * JUnit 5 Extension для логирования выполнения тестов и обработки результатов
 */
@Slf4j
public class TestExecutionExtension implements BeforeEachCallback, AfterEachCallback, TestWatcher {

    @Override
    public void beforeEach(ExtensionContext context) {
        String testName = context.getDisplayName();
        String className = context.getTestClass()
                .map(Class::getSimpleName)
                .orElse("Unknown");
        log.info("Starting test: {}.{}", className, testName);
    }

    @Override
    public void afterEach(ExtensionContext context) {
        String testName = context.getDisplayName();
        String className = context.getTestClass()
                .map(Class::getSimpleName)
                .orElse("Unknown");
        log.info("Finished test: {}.{}", className, testName);
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        String testName = context.getDisplayName();
        log.info("Test PASSED: {}", testName);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName();
        log.error("Test FAILED: {}", testName, cause);
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName();
        log.warn("Test ABORTED: {}", testName, cause);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        String testName = context.getDisplayName();
        log.warn("Test DISABLED: {}. Reason: {}", testName, reason.orElse("No reason provided"));
    }
}

