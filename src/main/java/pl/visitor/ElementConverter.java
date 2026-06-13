package pl.visitor;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Konwertuje listę elementów tekstowych przy użyciu wybranego odwiedzającego.
 */
public final class ElementConverter {

    public String convert(List<? extends TextElement> elements, TextElementVisitor<String> visitor) {
        Objects.requireNonNull(elements, "elements must not be null");
        Objects.requireNonNull(visitor, "visitor must not be null");
        return elements.stream()
                .map(element -> element.accept(visitor))
                .collect(Collectors.joining());
    }

    public String convert(TextElementVisitor<String> visitor, TextElement... elements) {
        return convert(List.of(elements), visitor);
    }
}
