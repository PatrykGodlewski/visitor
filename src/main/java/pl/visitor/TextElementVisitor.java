package pl.visitor;

/**
 * Odwiedzający elementy tekstowe — logika konwersji do wybranej reprezentacji
 * jest w implementacjach tego interfejsu, a nie w samych elementach.
 */
public interface TextElementVisitor<T> {

    T visit(Plain plain);

    T visit(Link link);

    T visit(Bold bold);
}
