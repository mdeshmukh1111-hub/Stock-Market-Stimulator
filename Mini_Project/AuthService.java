import java.util.ArrayList;

public abstract class AuthService {
    public abstract void register(String username, String password) throws CustomException;

    public abstract User login(String username, String password) throws CustomException;
}

class SimpleAuthService extends AuthService {
    private ArrayList<User> users = new ArrayList<>();

    @Override
    public void register(String username, String password) throws CustomException {
        if (username.isEmpty() || password.isEmpty()) {
            throw new CustomException("Username and password cannot be empty!");
        }

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                throw new CustomException("Username already exists!");
            }
        }

        users.add(new User(username, password));
    }

    @Override
    public User login(String username, String password) throws CustomException {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username) && user.checkPassword(password)) {
                return user;
            }
        }

        throw new CustomException("Invalid username or password!");
    }
}
