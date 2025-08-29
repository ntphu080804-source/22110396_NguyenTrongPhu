package dao;
import java.sql.*;
import connection.DBConnection;
import model.User;
public class UserDaoImpl implements UserDao{
	Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    @Override
    public void insert(User user) {
        String sql = "INSERT INTO [User1](email, username, fullname, password, avatar, roleid, phone, createddate) VALUES (?,?,?,?,?,?,?,?)";
        try {
            conn = new DBConnection().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getFullName());
            ps.setString(4, user.getPassWord());
            ps.setString(5, user.getAvatar());
            ps.setInt(6, user.getRoleid());
            ps.setString(7, user.getPhone());
            ps.setDate(8, user.getCreatedDate());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public boolean checkExistUsername(String username) {
        return checkExist("select * from [User1] where username = ?", username);
    }

    

    private boolean checkExist(String query, String value) {
        boolean duplicate = false;
        try {
            conn = new DBConnection().getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, value);
            rs = ps.executeQuery();
            if (rs.next()) duplicate = true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return duplicate;
    }
}
