package library;

import Library.User;

public class AuthService {

    private User user;

    public void register(String username, String password) {

        user = new User(username, password);
        System.out.println("Registration successful");
    }

    public boolean login(String username, String password) {

        if (user == null) {
            System.out.println("No user registered");
            return false;
        }

        if (user.getUsername().equals(username)
                && user.getPassword().equals(password)) {

            System.out.println("Login successful");
            return true;
        }

        System.out.println("Login Failed!");
        System.out.println("Invalid username or password.");
        return false;
    }
}