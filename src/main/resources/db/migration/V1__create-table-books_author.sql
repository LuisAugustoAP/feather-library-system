CREATE TABLE IF NOT EXISTS authors(
    id SERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    born DATE NOT NULL,
    born_city TEXT
);

CREATE TABLE IF NOT EXISTS books(
    id SERIAL PRIMARY KEY,
    title TEXT NOT NULL,
    author_id SERIAL NOT NULL,
    FOREIGN KEY (author_id) REFERENCES authors (id),
    volume INTEGER,
    publish_date DATE NOT NULL,
    publisher TEXT NOT NULL
);
