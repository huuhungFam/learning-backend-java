package course.examples.jpa;

import jakarta.persistence.*;

@Entity
@Table(name = "reading_entries")
public class ReadingEntry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String title;
    @Version private Long version;

    protected ReadingEntry() {} // JPA needs a no-arg constructor.
    public ReadingEntry(String title) { this.title = title; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Long getVersion() { return version; }
    public void rename(String title) { this.title = title; }
}
