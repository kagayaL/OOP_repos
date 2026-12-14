package ru.nsu.kagaya.task151.markdown;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Таблица.
 */
public class Table extends Element {
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 1;
    public static final int ALIGN_CENTER = 2;

    private final List<Integer> alignments;
    private final List<List<Element>> rows;

    /**
     * Конструктор из строителя.
     *
     * @param builder строитель таблицы.
     */
    private Table(Builder builder) {
        this.alignments = List.copyOf(builder.alignments);
        this.rows = builder.rows.stream().map(List::copyOf).toList();
    }

    @Override
    public String toString() {
        if (rows.isEmpty()) {
            return "";
        }

        int colsCount = rows.stream().mapToInt(List::size).max().orElse(0);
        // Заполняем список длиной colsCount тройками (минимальная ширина "---")
        List<Integer> colWidths = new ArrayList<>(Collections.nCopies(colsCount, 3));

        // 1. Вычисляем максимальную ширину каждого столбца
        for (List<Element> row : rows) {
            for (int c = 0; c < row.size(); c++) {
                int maxWidth = Math.max(colWidths.get(c), row.get(c).toString().length());
                colWidths.set(c, maxWidth);
            }
        }

        StringBuilder sb = new StringBuilder();

        // 2. Первая строка — заголовок таблицы
        sb.append(formatRow(rows.get(0), colWidths)).append("\n");

        // 3. Вторая строка — разделитель с выравниванием
        sb.append("|");
        for (int c = 0; c < colsCount; c++) {
            int align = c < alignments.size() ? alignments.get(c) : ALIGN_LEFT;
            int width = colWidths.get(c);
            String dash = switch (align) {
                case ALIGN_RIGHT -> " " + "-".repeat(width) + ":|";
                case ALIGN_CENTER -> ":" + "-".repeat(width) + ":|";
                default -> " " + "-".repeat(width) + " |";
            };
            sb.append(dash);
        }

        // 4. Остальные строки (данные)
        for (int r = 1; r < rows.size(); r++) {
            sb.append("\n").append(formatRow(rows.get(r), colWidths));
        }

        return sb.toString();
    }

    /**
     * Форматирует строку таблицы.
     *
     * @param row ячейки строки.
     * @param colWidths ширины столбцов.
     * @return отформатированная строка.
     */
    private String formatRow(List<Element> row, List<Integer> colWidths) {
        StringBuilder sb = new StringBuilder("|");
        for (int c = 0; c < colWidths.size(); c++) {
            String val = c < row.size() ? row.get(c).toString() : "";
            int align = c < alignments.size() ? alignments.get(c) : ALIGN_LEFT;
            sb.append(" ").append(pad(val, colWidths.get(c), align)).append(" |");
        }
        return sb.toString();
    }

    /**
     * Дополняет текст пробелами до нужной ширины.
     *
     * @param text текст ячейки.
     * @param width ширина столбца.
     * @param align тип выравнивания.
     * @return выровненная строка.
     */
    private String pad(String text, int width, int align) {
        int spaces = width - text.length();
        if (spaces <= 0) {
            return text;
        }
        return switch (align) {
            case ALIGN_RIGHT -> " ".repeat(spaces) + text;
            case ALIGN_CENTER -> " ".repeat(spaces / 2) + text + " ".repeat(spaces - spaces / 2);
            default -> text + " ".repeat(spaces);
        };
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Table table)) {
            return false;
        }
        return Objects.equals(alignments, table.alignments) && Objects.equals(rows, table.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alignments, rows);
    }

    /**
     * Строитель таблицы.
     */
    public static class Builder {
        private List<Integer> alignments = new ArrayList<>();
        private final List<List<Element>> rows = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Задает выравнивание столбцов.
         *
         * @param alignments константы выравнивания.
         * @return текущий строитель.
         */
        public Builder withAlignments(Integer... alignments) {
            this.alignments = List.of(alignments);
            return this;
        }

        /**
         * Устанавливает лимит строк в таблице.
         *
         * @param limit максимальное количество строк.
         * @return текущий строитель.
         */
        public Builder withRowLimit(int limit) {
            if (limit < 0) {
                throw new IllegalArgumentException("Row limit cannot be negative");
            }
            this.rowLimit = limit;
            return this;
        }

        /**
         * Добавляет строку в таблицу.
         *
         * @param cells ячейки строки.
         * @return текущий строитель.
         */
        public Builder addRow(Object... cells) {
            if (rows.size() < rowLimit) {
                List<Element> row = List.of(cells).stream()
                        .map(Element::toElement)
                        .toList();
                rows.add(row);
            }
            return this;
        }

        /**
         * Создает таблицу.
         *
         * @return экземпляр Table.
         */
        public Table build() {
            return new Table(this);
        }
    }
}