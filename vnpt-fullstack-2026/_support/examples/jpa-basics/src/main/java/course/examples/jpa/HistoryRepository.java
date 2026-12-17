package course.examples.jpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface HistoryRepository extends JpaRepository<EntryHistory, Long> {
    @Query("select new course.examples.jpa.HistoryView(h.id, h.entry.title, h.event) from EntryHistory h order by h.id")
    List<HistoryView> readViews();
}
