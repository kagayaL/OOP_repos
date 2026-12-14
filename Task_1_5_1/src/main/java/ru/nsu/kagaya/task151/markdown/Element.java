package ru.nsu.kagaya.task151.markdown;

/**
 * Абстрактный класс элемента markdown.
 */
public abstract class Element {

    /**
     * Сериализация элемента в строку Markdown.
     */
    @Override
    public abstract String toString();

    /**
     * Перегрузка эквала.
     *
     * @param o   the reference object with which to compare.
     * @return эквивалентны ли объекты.
     */
    @Override
    public abstract boolean equals(Object o);

    /**
     * Перегрузка хеш-кода.
     *
     * @return хеш-код.
     */
    @Override
    public abstract int hashCode();

    /**
     * Метод для превращения произвольного объекта в md Element.
     */
    protected static Element toElement(Object obj) {
        if (obj instanceof Element e) {
            return e;
        }
        return new Text(String.valueOf(obj));
    }
}