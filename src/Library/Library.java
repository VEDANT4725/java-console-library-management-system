package Library;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Transaction> transactions =new ArrayList<>();


    public Library(){
        books.add(new Book(1, "Java Programming", "James Gosling"));
        books.add(new Book(2, "Clean Code", "Robert Martin"));
        books.add(new Book(3, "Data Structures", "Mark Allen"));
    }

    public void showBooks(){

        for(Book b : books){
            System.out.println("Id : " + b.getId());
            System.out.println("Title : " + b.getTitle());
            System.out.println("Author : " + b.getAuthor());
            System.out.println("Available : " + (b.isAvailable()?"yes":"no"));
            System.out.println("----------------------------------------------------");
        }
    }

    public Book getBook(int id){
        for(Book b : books){
            if(b.getId() == id){
                return b;
            }
        }
        return null;
    }

    public void addBook(int id, String Title,String Author){
        books.add(new Book(id,Title, Author));
        System.out.println("Book added successfully");;
    }

    public void borrowBook(int id, String username){
        Book book=getBook(id);

        if (book == null){
            System.out.println("Book not found");
            return;
        }

        if(!book.isAvailable()){
            System.out.println("book issued already sorry");
        }

        book.borrow();

        Transaction t = new Transaction(id, username);
        transactions.add(t);

        System.out.println("Book issued successfully");
    }

    public void returnBook(int id) {

        Book book = getBook(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        boolean transactionFound = false;

        for (Transaction t : transactions) {

            if (t.getBookId() == id && t.getStatus().equals("Issued")) {

                t.returnBook(); // return date set
                transactionFound = true;
                break;
            }
        }

        if (!transactionFound) {
            System.out.println("No active issue found for this book");
            return;
        }

        book.returnBook(); // book available again

        System.out.println("Book returned successfully");
    }

    public void showHistory() {

        System.out.println("\n===== ISSUE HISTORY =====");

        for (Transaction t : transactions) {
            t.display();
        }
    }

}
