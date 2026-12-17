package course.examples.jpa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
class PersistenceTest {
    @Container static PostgreSQLContainer db = new PostgreSQLContainer("postgres:19.0");
    @DynamicPropertySource static void database(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", db::getJdbcUrl);
        r.add("spring.datasource.username", db::getUsername);
        r.add("spring.datasource.password", db::getPassword);
    }
    @Autowired EntryService service;
    @Autowired JdbcTemplate jdbc;
    @Autowired EntityManagerFactory entityManagerFactory;
    @BeforeEach void reset() {
        jdbc.update("DELETE FROM entry_history");
        jdbc.update("DELETE FROM reading_entries");
    }
    // No @Transactional on the test: reads happen after the service transaction ends.
    @Test void managedChangeCommitsWithoutASecondSave() {
        Long id = service.createAndRename("Draft", "Published");
        assertEquals("Published", jdbc.queryForObject("SELECT title FROM reading_entries WHERE id=?", String.class, id));
        assertEquals(1, jdbc.queryForObject("SELECT count(*) FROM entry_history", Integer.class));
    }
    @Test void flushedSqlStillRollsBack() {
        assertThrows(IllegalStateException.class, () -> service.createAndFail("Rollback"));
        assertEquals(0, jdbc.queryForObject("SELECT count(*) FROM reading_entries", Integer.class));
        assertEquals(0, jdbc.queryForObject("SELECT count(*) FROM entry_history", Integer.class));
    }
    @Test void foreignKeyMappingLoadsInsideServiceTransaction() {
        service.createAndRename("First", "Final");
        assertEquals("Final", service.firstHistoryTitle());
    }
    @Test void staleClientCannotOverwriteTheNewTitle() {
        Long id = service.createAndRename("First", "Published");
        Long version = jdbc.queryForObject("SELECT version FROM reading_entries WHERE id=?", Long.class, id);
        service.rename(id, version, "Editor A");
        assertThrows(IllegalArgumentException.class, () -> service.rename(id, version, "Editor B"));
        assertEquals("Editor A", jdbc.queryForObject("SELECT title FROM reading_entries WHERE id=?", String.class, id));
        assertEquals(version + 1, jdbc.queryForObject("SELECT version FROM reading_entries WHERE id=?", Long.class, id));
    }

    @Test void projectionKeepsDataAndAvoidsPerEntryLoads() {
        for (int i = 1; i <= 5; i++) service.createAndRename("Draft " + i, "Published " + i);
        var stats = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        stats.setStatisticsEnabled(true);
        try {
            stats.clear();
            var titles = service.historyEntryTitles();
            long lazyQueries = stats.getPrepareStatementCount();
            stats.clear();
            var views = service.historyViews();
            long projectionQueries = stats.getPrepareStatementCount();
            assertEquals(5, views.size());
            assertEquals(titles.stream().sorted().toList(), views.stream().map(HistoryView::entryTitle).sorted().toList());
            assertTrue(views.stream().allMatch(v -> v.event().equals("CREATED")));
            assertEquals(1, projectionQueries);
            assertTrue(lazyQueries > projectionQueries, "baseline must actually demonstrate extra relation queries");
        } finally {
            stats.setStatisticsEnabled(false);
        }
    }
}
