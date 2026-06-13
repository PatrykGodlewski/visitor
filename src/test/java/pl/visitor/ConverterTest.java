package pl.visitor;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConverterTest {

    private final List<TextElement> sampleElements = List.of(
            new Plain("To jest "),
            new Link("test", "https://foo.io"),
            new Bold("!")
    );

    @Test
    void testSimpleTextConvToHtml() {
        assertEquals(
                "To jest <a href=\"https://foo.io\">test</a><b>!</b>",
                new HtmlConverter().convert(sampleElements)
        );
    }

    @Test
    void testSimpleTextConvToMarkdown() {
        assertEquals(
                "To jest [test](https://foo.io)**!**",
                new MarkdownConverter().convert(sampleElements)
        );
    }

    @Test
    void eachElementCanBeConvertedIndividuallyToHtml() {
        var visitor = new HtmlVisitor();

        assertEquals("To jest ", new Plain("To jest ").accept(visitor));
        assertEquals("<a href=\"https://foo.io\">test</a>", new Link("test", "https://foo.io").accept(visitor));
        assertEquals("<b>!</b>", new Bold("!").accept(visitor));
    }

    @Test
    void eachElementCanBeConvertedIndividuallyToMarkdown() {
        var visitor = new MarkdownVisitor();

        assertEquals("To jest ", new Plain("To jest ").accept(visitor));
        assertEquals("[test](https://foo.io)", new Link("test", "https://foo.io").accept(visitor));
        assertEquals("**!**", new Bold("!").accept(visitor));
    }
}
