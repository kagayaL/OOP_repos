package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Ссылка.
 */
public class Link extends Element {
    private final Element text;
    private final String url;

    /**
     * Конструктор.
     *
     * @param text текст ссылки.
     * @param url сам юрл ссылки.
     */
    public Link(Object text, String url) {
        this.text = toElement(text);
        this.url = Objects.requireNonNull(url);
    }

    @Override
    public String toString() {
        return "[" + text + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Link link)) {
            return false;
        }
        return Objects.equals(text, link.text) && Objects.equals(url, link.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url);
    }
}