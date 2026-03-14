package Library;

import java.time.LocalDate;

public class Transaction {

    private int bookId;
    private String username;
    private LocalDate returnDate;
    private LocalDate issuedDate;
    private String status;

    public Transaction(int bookId, String username){
        this.bookId=bookId;
        this.username=username;
        this.issuedDate=LocalDate.now();
        this.status="Issued";

    }

    public int getBookId(){
        return bookId;
    }

    public String getStatus(){
        return status;
    }

    public void returnBook(){
        this.returnDate=LocalDate.now();
        this.status="returned";
    }

//    =================

    public void display(){
        System.out.println("Book ID: " + bookId);
        System.out.println("User: " + username);
        System.out.println("Issue Date: " + issuedDate);
        System.out.println("Return Date: " +
                (returnDate == null ? "Not Returned Yet" : returnDate));
        System.out.println("Status: " + status);
        System.out.println("---------------------------");
    }
}
