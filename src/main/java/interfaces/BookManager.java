package interfaces;

import java.io.IOException;

import classes.Book;
import exceptions.BookNotFoundException;
import exceptions.InvalidBookException;

public interface BookManager {
	 void addBook(Book book) throws InvalidBookException, IOException;
	    Book findBookByISBN(String isbn) throws BookNotFoundException, IOException;
	    void listBooks() throws IOException;
}
