package com.playwright.utils;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
public class FileUtils {

    /**
     * Создает директорию, если она не существует
     */
    public static void createDirectoryIfNotExists(String directoryPath) {
        try {
            Path path = Paths.get(directoryPath);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                log.info("Directory created: {}", directoryPath);
            }
        } catch (IOException e) {
            log.error("Failed to create directory: {}", directoryPath, e);
            throw new RuntimeException("Failed to create directory", e);
        }
    }

    /**
     * Проверяет существование файла
     */
    public static boolean fileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }

    /**
     * Получает абсолютный путь к файлу
     */
    public static String getAbsolutePath(String relativePath) {
        return Paths.get(relativePath).toAbsolutePath().toString();
    }
}

