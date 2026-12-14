package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Картинка.
 */
public class Image extends Element {
    private final String altText;
    private final String url;

    /**
     * Конструктор.
     *
     * @param altText альт текст.
     * @param url ссылка на картинку.
     */
    public Image(String altText, String url) {
        this.altText = Objects.requireNonNull(altText);
        this.url = Objects.requireNonNull(url);
    }

    @Override
    public String toString() {
        return "![" + altText + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Image image)) {
            return false;
        }
        return Objects.equals(altText, image.altText) && Objects.equals(url, image.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(altText, url);
    }
}