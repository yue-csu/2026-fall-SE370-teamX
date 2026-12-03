package service;

import dao.UserDAOInterface;
import model.User;
import util.PasswordHasher;

public class AuthService {
    private final UserDAOInterface userDAO;
    public AuthService(UserDAOInterface userDAO) { this.userDAO=userDAO; }

    public User authenticate(String email,String password) {
        if(email==null||password==null)return null;
        User user=userDAO.findByEmail(email.trim());
        return user!=null && PasswordHasher.verify(password.toCharArray(),user.getPassword()) ? user : null;
    }

    public boolean register(String name,String email,String password) {
        if(name==null||name.trim().isEmpty()||email==null||!email.contains("@")||password==null||password.length()<8)return false;
        if(userDAO.findByEmail(email.trim())!=null)return false;
        User user=new User(userDAO.nextUserId(),name.trim(),email.trim(),PasswordHasher.hash(password.toCharArray()));
        return userDAO.addUser(user);
    }

    public boolean saveUser(User user) { return userDAO.updateUser(user); }
}
