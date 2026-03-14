package Library;

import Library.Library;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();
    static library.AuthService auth = new library.AuthService();
    static String currentUser;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== ONLINE LIBRARY =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    if (login())
                        bookMenu();
                    break;

                case 3:
                    System.out.println("Thank you for using library system.");
                    System.exit(0);
            }
        }
    }

    static void register() {

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        auth.register(user, pass);
    }

    static boolean login() {

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (auth.login(user, pass)) {
            currentUser = user;
            return true;
        }

        return false;
    }

    static void bookMenu() {

        while (true) {

            System.out.println("\n===== BOOK MENU =====");
            System.out.println("1 Show Books");
            System.out.println("2 Add Book");
            System.out.println("3 Borrow Book");
            System.out.println("4 Return Book");
            System.out.println("5 Issue History");
            System.out.println("6 Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    library.showBooks();
                    break;

                case 2:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    library.addBook(id, title, author);
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    library.borrowBook(sc.nextInt(), currentUser);
                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 5:

                    library.showHistory();
                    break;

                case 6:
                    return;
            }
        }
    }
}