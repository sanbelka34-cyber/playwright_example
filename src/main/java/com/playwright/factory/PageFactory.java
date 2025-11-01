package com.playwright.factory;

import com.microsoft.playwright.Page;
import com.playwright.pages.BasePage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.Constructor;

/**
 * Фабрика для создания экземпляров Page Objects
 */
@Slf4j
@Component
public class PageFactory {

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * Создает экземпляр Page Object
     * @param pageClass класс Page Object
     * @param page экземпляр Playwright Page
     * @param <T> тип Page Object
     * @return экземпляр Page Object
     */
    public <T extends BasePage> T createPage(Class<T> pageClass, Page page) {
        try {
            Constructor<T> constructor = pageClass.getConstructor(Page.class);
            T pageObject = constructor.newInstance(page);
            
            // Пытаемся заинжектить зависимости Spring, если есть
            applicationContext.getAutowireCapableBeanFactory().autowireBean(pageObject);
            
            return pageObject;
        } catch (Exception e) {
            log.error("Failed to create page object: {}", pageClass.getName(), e);
            throw new RuntimeException("Failed to create page object", e);
        }
    }
}

