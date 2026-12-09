package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Преобразует строку из query-параметра priority в {@link TaskPriority}.
 * Пустой параметр означает "без фильтра", неизвестное значение - ошибка клиента (HTTP 400).
 */
@Component
public class TaskPriorityParser {

    public TaskPriority parse(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return null; // фильтр по приоритету не задан
        }
        String normalized = rawValue.trim().toUpperCase(Locale.ROOT);
        try {
            return TaskPriority.valueOf(normalized);
        } catch (IllegalArgumentException e) {
            System.err.println("bad priority: " + rawValue); // TODO убрать, проверка CI
            // не глотаем исключение: оборачиваем в доменное и передаём причину дальше
            throw new InvalidTaskPriorityException(rawValue, e);
        }
    }
}
