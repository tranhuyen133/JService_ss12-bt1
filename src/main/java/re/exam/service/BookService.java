package re.exam.service;

import re.exam.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book create(Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book updated) {
        Optional<Book> existing = findById(id);
        if (existing.isPresent()) {
            Book book = existing.get();
            book.setTitle(updated.getTitle());
            book.setAuthor(updated.getAuthor());
            book.setPrice(updated.getPrice());
            return Optional.of(book);
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
