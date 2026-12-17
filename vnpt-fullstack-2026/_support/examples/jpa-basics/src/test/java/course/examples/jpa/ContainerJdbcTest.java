package course.examples.jpa;

import java.sql.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
class ContainerJdbcTest {
    @Container static PostgreSQLContainer db = new PostgreSQLContainer("postgres:19.0");
    Connection connect() throws SQLException {
        return DriverManager.getConnection(db.getJdbcUrl(), db.getUsername(), db.getPassword());
    }
    @BeforeEach void reset() throws SQLException {
        try (var c = connect(); var s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS tc_notes(code text PRIMARY KEY)");
            s.execute("DELETE FROM tc_notes");
        }
    }
    @Test void writesAndReadsOneRow() throws SQLException {
        try (var c = connect(); var s = c.createStatement()) {
            s.executeUpdate("INSERT INTO tc_notes VALUES('EXAMPLE')");
            try (var rs = s.executeQuery("SELECT code FROM tc_notes")) {
                assertTrue(rs.next()); assertEquals("EXAMPLE", rs.getString(1)); assertFalse(rs.next());
            }
        }
    }
    @Test void emptyFixtureDoesNotDependOnAnotherTest() throws SQLException {
        try (var c = connect(); var s = c.createStatement(); var rs = s.executeQuery("SELECT count(*) FROM tc_notes")) {
            assertTrue(rs.next()); assertEquals(0, rs.getInt(1));
        }
    }
}
