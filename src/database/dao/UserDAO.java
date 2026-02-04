package database.dao;

import database.model.UserModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserDAO {
    private String selectCommand = "SELECT * FROM users";
    private PreparedStatement pstSelectAll;

    private String insertCommand = "INSERT INTO users (username,password) VALUES (?,?)";
    private PreparedStatement pstInsert;

    private String deleteCommand = "DELETE FROM users WHERE id=?";
    private PreparedStatement pstDelete;

    private String updateCommand = "UPDATE users SET password=? WHERE username=?";
    private PreparedStatement pstUpdate;

    public UserDAO(final Connection connection) throws SQLException {
        pstSelectAll = connection.prepareStatement(selectCommand);
        pstInsert = connection.prepareStatement(insertCommand);
        pstDelete = connection.prepareStatement(deleteCommand);
        pstUpdate = connection.prepareStatement(updateCommand);
    }

    public int insertUser(UserModel userModel) throws SQLException {
        pstInsert.clearParameters();
        pstInsert.setString(1, userModel.getUsername());
        pstInsert.setString(2, userModel.getPassword());

        return pstInsert.executeUpdate();
    }

    public ArrayList<UserModel> getAllUsers() throws SQLException {
        ArrayList<UserModel> users = new ArrayList<>();

        ResultSet result = pstSelectAll.executeQuery();
        while (result.next()) {
            UserModel user = new UserModel();
            user.setId(result.getInt("id"));
            user.setUsername(result.getString("username"));
            user.setPassword(result.getString("password"));
            users.add(user);
        }

        return users;
    }

    public int deleteUser(final int id) throws SQLException {
        pstDelete.clearParameters();
        pstDelete.setInt(1, id);

        return pstDelete.executeUpdate();
    }

    public int updateUser(final String newPassword, final String username) throws SQLException {
        pstUpdate.clearParameters();
        pstUpdate.setString(1, newPassword);
        pstUpdate.setString(2, username);

        return pstUpdate.executeUpdate();
    }
}
