package pl.visitor;

import java.util.List;

/**
 * Konwertuje listę elementów tekstowych do jednego ciągu Markdown.
 */
public final class MarkdownConverter {

    private final ElementConverter converter = new ElementConverter();
    private final MarkdownVisitor visitor = new MarkdownVisitor();

    public String convert(List<? extends TextElement> elements) {
        return converter.convert(elements, visitor);
    }

    public String convert(TextElement... elements) {
        return converter.convert(visitor, elements);
    }
}
