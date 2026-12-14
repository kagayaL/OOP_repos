package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Кавычки.
 */
public class Quote extends Element {
    private final Element content;

    /**
     * Конструктор.
     *
     * @param content содержимое кавычек.
     */
    public Quote(Object content) {
        this.content = toElement(content);
    }

    @Override
    public String toString() {
        return "> " + content.toString().replace("\n", "\n> ");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Quote quote)) {
            return false;
        }
        return Objects.equals(content, quote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}