package service;
import dao.UserDao;
import dao.UserDaoImpl;
import model.User;
import java.sql.Date;
public class UserServiceImpl implements UserService{
	UserDao userDao = new UserDaoImpl();

    @Override
    public void insert(User user) {
        userDao.insert(user);
    }

    @Override
    public boolean register(String username, String password) {
        if (userDao.checkExistUsername(username)) return false;
        long millis = System.currentTimeMillis();
        Date date = new Date(millis);
        userDao.insert(new User( username, password));
        return true;
    }

    @Override
    public boolean checkExistUsername(String username) { return userDao.checkExistUsername(username); }
}
