import java.util.List;

public class UserService {
    private List<User> userDatabase;

    public UserService(List<User> userDatabase) {
        this.userDatabase = userDatabase;
    }

    /**
     * @param userId 
     * @return 
     */
    public boolean validateUser(String userId) {
        User user = findUserById(userId);
        return user != null && user.isValid();
    }

    /**
     * @param userId 
     * @return 
     */
    public User getUserById(String userId) {
        return findUserById(userId);
    }

    private User findUserById(String userId) {
        return userDatabase.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }
}
