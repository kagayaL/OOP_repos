package ru.nsu.kagaya.task151.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/**
 * тесты Markdown.
 */
class MarkdownTest {

    @Test
    void testText() {
        assertEquals("hi", new Text("hi").toString());
        assertEquals("**hi**", new Text.Bold("hi").toString());
        assertEquals("*hi*", new Text.Italic("hi").toString());
        assertEquals("~~hi~~", new Text.StrikeThrough("hi").toString());
        assertEquals("`hi`", new Text.Code("hi").toString());

        assertEquals(new Text.Bold("hi"), new Text.Bold("hi"));
        assertNotEquals(new Text.Bold("hi"), new Text.Italic("hi"));
    }

    @Test
    void testHeading() {
        Heading h = new Heading(2, "Title");
        assertEquals("## Title", h.toString());
        assertEquals(new Heading(2, "Title"), h);
    }

    @Test
    void testQuote() {
        Quote q = new Quote("Some quote");
        assertEquals("> Some quote", q.toString());
        assertEquals(new Quote("Some quote"), q);
    }

    @Test
    void testLinkAndImage() {
        Link link = new Link("Site", "https://example.com");
        Image image = new Image("Pic", "pic.png");

        assertEquals("[Site](https://example.com)", link.toString());
        assertEquals("![Pic](pic.png)", image.toString());
        assertEquals(new Link("Site", "https://example.com"), link);
        assertEquals(new Image("Pic", "pic.png"), image);
    }

    @Test
    void testCodeBlock() {
        CodeBlock block = new CodeBlock("java", "int a = 1;");
        assertEquals("```java\nint a = 1;\n```", block.toString());
        assertEquals(new CodeBlock("java", "int a = 1;"), block);
    }

    @Test
    void testListAndTask() {
        MarkdownList list = new MarkdownList.Builder()
                .ordered(false)
                .addItem("One")
                .addItem(new Task(true, "Done"))
                .build();

        assertEquals("- One\n- [x] Done", list.toString());
    }

    @Test
    void testTable() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .addRow("A", "B")
                .addRow(1, new Text.Bold("2"))
                .build();

        String expected = """
                |   A | B     |
                | ---:| ----- |
                |   1 | **2** |""";

        assertEquals(expected, table.toString());
    }
}