CREATE TABLE reading_entries (
  id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  title varchar(120) NOT NULL CHECK(length(trim(title)) > 0),
  version bigint NOT NULL DEFAULT 0
);
CREATE TABLE entry_history (
  id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  entry_id bigint NOT NULL REFERENCES reading_entries(id),
  event varchar(30) NOT NULL
);
