package course.author;
import java.security.Principal;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.server.ResponseStatusException;
@RestController
class NoteApi {
 private final JdbcTemplate jdbc;
 NoteApi(JdbcTemplate jdbc) {this.jdbc=jdbc;}
 record Draft(String body) {}
 @GetMapping("/api/auth/csrf") Map<String,String> csrf(CsrfToken token) {return Map.of("headerName",token.getHeaderName());}
 @GetMapping("/api/auth/me") Map<String,String> me(Principal p) {return Map.of("name",p.getName());}
 @PostMapping("/api/notes") ResponseEntity<Map<String,Object>> create(@RequestBody Draft draft,Principal p) {
  if(draft.body()==null || draft.body().isBlank() || draft.body().length()>120) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
  Long id=jdbc.queryForObject("INSERT INTO author_notes(owner_name,body) VALUES (?,?) RETURNING id",Long.class,p.getName(),draft.body());
  return ResponseEntity.status(201).body(Map.of("id",id,"body",draft.body()));
 }
 @GetMapping("/api/notes/{id}") Map<String,Object> get(@PathVariable long id, Principal p) {
  var rows=jdbc.queryForList("SELECT id,body FROM author_notes WHERE id=? AND owner_name=?",id,p.getName());
  if(rows.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
  return rows.getFirst();
 }
}
