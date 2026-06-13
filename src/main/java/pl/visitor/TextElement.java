package pl.visitor;

/**
 * Fragment tekstu akceptujący odwiedzającego (wzorzec Visitor).
 */
public sealed interface TextElement permits Plain, Link, Bold {

    <T> T accept(TextElementVisitor<T> visitor);
}
