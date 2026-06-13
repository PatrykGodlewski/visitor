package pl.visitor;

/**
 * Wspólna logika budowania znaczników HTML.
 */
final class Html {

    private Html() {
    }

    static String tag(String name, String content) {
        return "<%s>%s</%s>".formatted(name, content, name);
    }

    static String anchor(String href, String content) {
        return "<a href=\"%s\">%s</a>".formatted(href, content);
    }
}
