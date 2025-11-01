# Playwright Java Test Framework

Эталонная структура для написания автотестов на Playwright Java с использованием Spring Framework и JUnit 5.

## Структура проекта

```
src/
├── main/
│   ├── java/
│   │   └── com/playwright/
│   │       ├── config/          # Конфигурация Spring и Playwright
│   │       ├── base/            # Базовые классы для тестов
│   │       ├── pages/           # Page Object классы
│   │       │   ├── BasePage.java
│   │       │   └── example/     # Примеры Page Objects
│   │       ├── factory/         # Фабрики для создания объектов
│   │       ├── utils/           # Утилиты
│   │       └── listeners/       # TestNG слушатели
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/playwright/
            └── tests/           # Тесты
                └── example/     # Примеры тестов
```

## Основные компоненты

### 1. BaseTest
Базовый класс для всех тестов, предоставляет:
- Автоматическую настройку и очистку браузера
- Методы для навигации и скриншотов
- Интеграцию со Spring для dependency injection

### 2. BasePage
Базовый класс для всех Page Objects, предоставляет:
- Общие методы для работы с элементами
- Логирование действий
- Ожидания и проверки элементов

### 3. PlaywrightConfig
Spring конфигурация для управления экземплярами Playwright:
- Настройка браузера (chromium, firefox, webkit)
- Управление жизненным циклом браузера
- Конфигурация через application.properties

### 4. TestExecutionExtension
JUnit 5 Extension для логирования и отслеживания выполнения тестов:
- Автоматическое логирование начала и конца тестов
- Обработка результатов (успех, провал, отмена)
- Можно расширять для дополнительной функциональности

## Настройка

1. Установите зависимости:
```bash
mvn clean install
```

2. Установите браузеры Playwright:
```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

3. Настройте `src/main/resources/application.properties`:
```properties
playwright.browser=chromium
playwright.headless=true
playwright.timeout=30000
playwright.baseUrl=https://your-site.com
```

## Написание тестов

### Создание Page Object

```java
public class MyPage extends BasePage {
    
    private static final String BUTTON = "button#submit";
    
    public MyPage(Page page) {
        super(page);
    }
    
    public void clickButton() {
        clickWhenVisible(BUTTON);
    }
}
```

### Создание теста

```java
@Slf4j
public class MyTest extends BaseTest {
    
    private MyPage myPage;
    
    private MyPage getMyPage() {
        if (myPage == null) {
            myPage = new MyPage(page);
        }
        return myPage;
    }
    
    @Test
    @DisplayName("Проверка функциональности")
    public void testSomething() {
        navigateToPath("/my-page");
        getMyPage().clickButton();
        // проверки
    }
}
```

## Запуск тестов

```bash
# Запуск всех тестов
mvn test

# Запуск конкретного теста
mvn test -Dtest=ExampleTest

# Запуск тестов по тегу (используя @Tag)
mvn test -Dgroups=smoke
```

## Расширение функциональности

Проект спроектирован для легкого расширения:
- Добавление новых Page Objects: создайте класс, наследующий `BasePage`
- Добавление утилит: разместите в пакете `utils`
- Настройка конфигурации: используйте `application.properties`
- Кастомные extensions: добавьте в пакет `extensions` и используйте `@ExtendWith`

## Лучшие практики

1. Используйте Page Object Model для инкапсуляции работы со страницами
2. Храните локаторы в константах внутри Page Objects
3. Используйте Spring для управления жизненным циклом браузера и конфигурацией
4. Логируйте важные действия в тестах
5. Используйте ожидания вместо жестких пауз
6. Делайте скриншоты при падении тестов (можно расширить TestExecutionExtension)
7. Используйте @DisplayName для читаемых имен тестов
8. Группируйте тесты с помощью @Tag для категоризации

