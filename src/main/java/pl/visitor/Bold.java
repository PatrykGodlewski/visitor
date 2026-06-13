package pl.visitor;

import java.util.Objects;

public record Bold(String text) implements TextElement {

    public Bold {
        Objects.requireNonNull(text, "text must not be null");
    }

    @Override
    public <T> T accept(TextElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
