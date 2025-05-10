package service;

import model.User;
import repository.UserRepository;
import java.util.regex.Pattern;

public class AuthService {
    private UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public boolean isValidName(String name) {
        return name != null && !name.isEmpty();
    }

    public boolean isValidEmail(String email) {
        return email != null && Pattern.matches("^[\\w.+\\-]+@gmail\\.com$", email.toLowerCase());
    }

    public boolean isValidUsername(String username) {
        return username != null && !username.isEmpty() && userRepository.findByUsername(username) == null;
    }

    public boolean isValidPassword(String password) {
        return password != null && password.length() >= 8;
    }

    public boolean doPasswordsMatch(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }

    public boolean registerUser(String name, String email, String username,
                                String password, String confirmPassword) {
        // Validate all inputs
        if (!isValidName(name) || !isValidEmail(email) ||
                !isValidUsername(username) || !isValidPassword(password) ||
                !doPasswordsMatch(password, confirmPassword)) {
            return false;
        }

        // Create new user
        User user = new User(name, email, username, password);
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
