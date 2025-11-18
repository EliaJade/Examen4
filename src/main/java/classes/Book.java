package classes;

public class Book {
	private String isbn;
    private String title;
    private String author;
    private double price;

    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return isbn + ";" + title + ";" + author + ";" + price;
    }

    public static Book fromString(String line) {
        String[] parts = line.split(";");
        return new Book(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]));
    }
    
}
