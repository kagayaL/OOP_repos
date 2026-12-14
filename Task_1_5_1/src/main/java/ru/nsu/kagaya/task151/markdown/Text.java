package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Класс реализующий текст с форматированием.
 */
public class Text extends Element {
    protected final Element content;

    /**
     * Конструктор.
     *
     * @param text текст.
     */
    public Text(String text) {
        this.content = new PlainText(text);
    }

    @Override
    public String toString() {
        return content.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

    /**
     * Для профилактики рекурсии.
     */
    private static class PlainText extends Element {
        private final String value;

        /**
         * Конструктор.
         *
         * @param value строковое значение.
         */
        PlainText(String value) {
            this.value = value;
        }

        @Override
        public String toString() { return value; }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof PlainText plainText)) {
                return false;
            }
            return Objects.equals(value, plainText.value);
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }

    /**
     * Жирный текст.
     */
    public static class Bold extends Text {
        /**
         * Конструктор.
         *
         * @param text текст.
         */
        public Bold(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "**" + content + "**";
        }
    }

    /**
     * Текст курсивом.
     */
    public static class Italic extends Text {
        /**
         * Конструктор.
         *
         * @param text текст.
         */
        public Italic(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "*" + content + "*";
        }
    }

    /**
     * Зачеркнутый текст.
     */
    public static class StrikeThrough extends Text {
        /**
         * Конструктор.
         *
         * @param text текст.
         */
        public StrikeThrough(String text) { super(text); }

        @Override
        public String toString() {
            return "~~" + content + "~~";
        }
    }

    /**
     * Однострочный код.
     */
    public static class Code extends Text {
        /**
         * Конструктор.
         *
         * @param text текст кода.
         */
        public Code(String text) {
            super(text);
        }

        @Override
        public String toString() {
            return "`" + content + "`";
        }
    }
}