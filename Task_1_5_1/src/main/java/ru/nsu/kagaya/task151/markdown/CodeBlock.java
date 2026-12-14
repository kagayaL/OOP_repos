package ru.nsu.kagaya.task151.markdown;

import java.util.Objects;

/**
 * Блок кода.
 */
public class CodeBlock extends Element {
    private final String language;
    private final String code;

    /**
     * Конструктор.
     *
     * @param language язык программирования.
     * @param code код.
     */
    public CodeBlock(String language, String code) {
        this.language = language == null ? "" : language;
        this.code = Objects.requireNonNull(code);
    }

    /**
     * Конструктор без языка.
     *
     * @param code код.
     */
    public CodeBlock(String code) {
        this("", code);
    }

    @Override
    public String toString() {
        return "```" + language + "\n" + code + "\n```";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CodeBlock codeBlock)) return false;
        return Objects.equals(language, codeBlock.language) && Objects.equals(code, codeBlock.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(language, code);
    }
}