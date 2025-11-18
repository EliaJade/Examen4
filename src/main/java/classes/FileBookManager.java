package classes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import exceptions.BookNotFoundException;
import exceptions.InvalidBookException;
import interfaces.BookManager;

public class FileBookManager implements BookManager {
    private Path filePath;

    public FileBookManager(String fileName) throws IOException {
        filePath = Paths.get(fileName);
        if (!Files.exists(filePath)) {
            Files.createFile(filePath);
        }
    }

    @Override
    public void addBook(Book book) throws InvalidBookException, IOException {
        if (book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new InvalidBookException("Book title cannot be empty");
        }
        Files.write(filePath, (book.toString() + "\n").getBytes(), StandardOpenOption.APPEND);
    }

    @Override
    public Book findBookByISBN(String isbn) throws BookNotFoundException, IOException {
        List<String> lines = Files.readAllLines(filePath);
        for (String line : lines) {
            Book book = Book.fromString(line);
            if (book.getIsbn().equals(isbn)) return book;
        }
        throw new BookNotFoundException("Book not found: " + isbn);
    }

    @Override
    public void listBooks() throws IOException {
        List<String> lines = Files.readAllLines(filePath);
        if (lines.isEmpty()) {
            System.out.println("No books in file.");
            return;
        }
        for (String line : lines) {
            Book book = Book.fromString(line);
            System.out.println(book.getIsbn() + " | " + book.getTitle() + " | " + book.getAuthor() + " | " + book.getPrice());
        }
    }
}
