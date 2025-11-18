package classes;

import java.io.IOException;
import java.sql.SQLException;

import exceptions.BookNotFoundException;
import exceptions.InvalidBookException;

public class Main {
	  public static void main(String[] args) {
	        try {
	            // --- File example ---
	            FileBookManager fileManager = new FileBookManager("books.txt");
	            Book book1 = new Book("978-123", "Java Basics", "Alice", 25.5);
	            Book book2 = new Book("978-456", "Advanced Java", "Bob", 35.0);

	            fileManager.addBook(book1);
	            fileManager.addBook(book2);

	            System.out.println("Books in file:");
	            fileManager.listBooks();

	            Book found = fileManager.findBookByISBN("978-123");
	            System.out.println("Found book: " + found.getTitle());

	            // --- Database example ---
	            OracleBookManager dbManager = new OracleBookManager();
	            dbManager.insertBook(book1);
	            dbManager.insertBook(book2);

	            System.out.println("\nBooks by Alice in DB:");
	            dbManager.queryBooksByAuthor("Alice");

	            dbManager.close();

	        } catch (InvalidBookException e) {
	            System.out.println("Invalid book: " + e.getMessage());
	        } catch (BookNotFoundException e) {
	            System.out.println("Book not found: " + e.getMessage());
	        } catch (IOException e) {
	            System.out.println("File error: " + e.getMessage());
	        } catch (SQLException | ClassNotFoundException e) {
	            System.out.println("DB error: " + e.getMessage());
	        }
	    }
}
