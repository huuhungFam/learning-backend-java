package course.examples.jpa;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EntryRepository extends JpaRepository<ReadingEntry, Long> {}
