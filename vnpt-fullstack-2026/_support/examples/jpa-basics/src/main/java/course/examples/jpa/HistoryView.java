package course.examples.jpa;

/** A projection contains values, not lazy entity references. */
public record HistoryView(Long id, String entryTitle, String event) {}
