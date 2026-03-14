package Library;

public class Book{
   private int id;
   private String title;
   private String Author;
   private boolean available = true;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.Author = author;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return Author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow(){
        available=false;
    }
    public void returnBook(){
        available=true;
    }
}
