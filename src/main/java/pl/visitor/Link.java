package pl.visitor;

import java.util.Objects;

public record Link(String text, String href) implements TextElement {

    public Link {
        Objects.requireNonNull(text, "text must not be null");
        Objects.requireNonNull(href, "href must not be null");
    }

    @Override
    public <T> T accept(TextElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
