package dao;
import model.User;
public interface UserDAOInterface {
    User findByEmail(String email);
    boolean addUser(User user);
    boolean updateUser(User user);
    int nextUserId();
}
