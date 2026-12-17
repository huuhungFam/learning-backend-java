package course.examples.jpa;

import java.util.Objects;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntryService {
    private final EntryRepository entries;
    private final HistoryRepository history;
    public EntryService(EntryRepository entries, HistoryRepository history) {
        this.entries = entries; this.history = history;
    }

    @Transactional
    public Long createAndRename(String first, String last) {
        var entry = entries.save(new ReadingEntry(first));
        entry.rename(last); // Managed: Hibernate detects this without a second save().
        history.save(new EntryHistory(entry, "CREATED"));
        return entry.getId();
    }

    @Transactional
    public void createAndFail(String title) {
        var entry = entries.saveAndFlush(new ReadingEntry(title));
        history.saveAndFlush(new EntryHistory(entry, "CREATED"));
        throw new IllegalStateException("demonstrate rollback after SQL was sent");
    }

    @Transactional
    public void rename(Long id, Long expectedVersion, String title) {
        var entry = entries.findById(id).orElseThrow();
        if (!Objects.equals(entry.getVersion(), expectedVersion)) {
            throw new IllegalArgumentException("stale client version");
        }
        entry.rename(title);
    }

    @Transactional(readOnly = true)
    public String firstHistoryTitle() {
        return history.findAll().getFirst().getEntry().getTitle();
    }

    @Transactional(readOnly = true)
    public List<String> historyEntryTitles() {
        return history.findAll().stream().map(h -> h.getEntry().getTitle()).toList();
    }

    @Transactional(readOnly = true)
    public List<HistoryView> historyViews() {
        return history.readViews();
    }
}
