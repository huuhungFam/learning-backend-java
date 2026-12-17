package course.examples.jpa;

import jakarta.persistence.*;

@Entity
@Table(name = "entry_history")
public class EntryHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "entry_id", nullable = false)
    private ReadingEntry entry;
    @Column(nullable = false, length = 30)
    private String event;

    protected EntryHistory() {}
    public EntryHistory(ReadingEntry entry, String event) { this.entry = entry; this.event = event; }
    public ReadingEntry getEntry() { return entry; }
}
