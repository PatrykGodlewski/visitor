package pl.visitor;

/**
 * Odwiedzający konwertujący elementy do Markdown.
 */
public final class MarkdownVisitor implements TextElementVisitor<String> {

    @Override
    public String visit(Plain plain) {
        return plain.text();
    }

    @Override
    public String visit(Link link) {
        return "[%s](%s)".formatted(link.text(), link.href());
    }

    @Override
    public String visit(Bold bold) {
        return "**%s**".formatted(bold.text());
    }
}
