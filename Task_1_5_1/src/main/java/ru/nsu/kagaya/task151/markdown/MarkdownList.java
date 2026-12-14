package ru.nsu.kagaya.task151.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Список.
 */
public class MarkdownList extends Element {
    private final boolean isOrdered;
    private final List<Element> items;

    /**
     * Конструктор из строителя.
     *
     * @param builder строитель списка.
     */
    private MarkdownList(Builder builder) {
        this.isOrdered = builder.ordered;
        this.items = List.copyOf(builder.items);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            Element item = items.get(i);
            String prefix = isOrdered ? (i + 1) + ". " : "- ";
            // Если внутри списка другой список, добавляем отступ
            String itemStr = item.toString().replace("\n", "\n  ");
            sb.append(prefix).append(itemStr);
            if (i < items.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MarkdownList that)) {
            return false;
        }
        return isOrdered == that.isOrdered && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isOrdered, items);
    }

    /**
     * Строитель списка.
     */
    public static class Builder {
        private boolean ordered = false;
        private final List<Element> items = new ArrayList<>();

        /**
         * Задает тип списка.
         *
         * @param ordered true для нумерованного списка, false для маркированного.
         * @return текущий строитель.
         */
        public Builder ordered(boolean ordered) {
            this.ordered = ordered;
            return this;
        }

        /**
         * Добавляет элемент в список.
         *
         * @param item элемент списка.
         * @return текущий строитель.
         */
        public Builder addItem(Object item) {
            this.items.add(toElement(item));
            return this;
        }

        /**
         * Создает список.
         *
         * @return экземпляр MarkdownList.
         */
        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }
}