package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Заголовок.
 */
public class Heading extends Element {
    private final int level;
    private final Element content;

    /**
     * Конструктор.
     *
     * @param level уровень вложенности заголовка.
     * @param content содержимое.
     */
    public Heading(int level, Object content) {
        this.level = level;
        this.content = toElement(content);
    }

    @Override
    public String toString() {
        return "#".repeat(level) + " " + content;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Heading heading)) {
            return false;
        }
        return level == heading.level && Objects.equals(content, heading.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }
}