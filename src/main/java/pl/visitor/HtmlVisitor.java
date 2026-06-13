package pl.visitor;

/**
 * Odwiedzający konwertujący elementy do HTML.
 */
public final class HtmlVisitor implements TextElementVisitor<String> {

    @Override
    public String visit(Plain plain) {
        return plain.text();
    }

    @Override
    public String visit(Link link) {
        return Html.anchor(link.href(), link.text());
    }

    @Override
    public String visit(Bold bold) {
        return Html.tag("b", bold.text());
    }
}
