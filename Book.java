package librarymanagementsystem;

public class Book {
	public int bookId;
    public String title;
    public String author;
    public boolean available;
	
	    public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

		
	    
	    public Book(int bookId, String title, String author, boolean available) {
			this.bookId = bookId;
			this.title = title;
			this.author = author;
			this.available = available;
		}
		
}
