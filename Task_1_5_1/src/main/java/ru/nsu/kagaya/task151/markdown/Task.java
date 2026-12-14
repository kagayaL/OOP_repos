package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Задача.
 */
public class Task extends Element {
    private final boolean isCompleted;
    private final Element description;

    /**
     * Конструктор.
     *
     * @param isCompleted завершена ли.
     * @param description описание.
     */
    public Task(boolean isCompleted, Object description) {
        this.isCompleted = isCompleted;
        this.description = toElement(description);
    }

    @Override
    public String toString() {
        return (isCompleted ? "[x] " : "[ ] ") + description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task task)) return false;
        return isCompleted == task.isCompleted && Objects.equals(description, task.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isCompleted, description);
    }
}