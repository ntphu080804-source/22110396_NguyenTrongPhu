package service;
import model.User;
public interface UserService {
	void insert(User user);
    boolean register(String username, String password);
    boolean checkExistUsername(String username);
}
