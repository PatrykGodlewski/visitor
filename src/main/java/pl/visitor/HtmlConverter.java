package pl.visitor;

import java.util.List;

/**
 * Konwertuje listę elementów tekstowych do jednego ciągu HTML.
 */
public final class HtmlConverter {

    private final ElementConverter converter = new ElementConverter();
    private final HtmlVisitor visitor = new HtmlVisitor();

    public String convert(List<? extends TextElement> elements) {
        return converter.convert(elements, visitor);
    }

    public String convert(TextElement... elements) {
        return converter.convert(visitor, elements);
    }
}
