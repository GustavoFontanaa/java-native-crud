import database.ConnectionFactory;
import database.dao.UserDAO;
import database.model.UserModel;

import java.sql.Connection;
import java.sql.SQLException;

void main() {
    try {
        Connection connection = ConnectionFactory.getConnection("localhost", "3306", "crud", "root", "root");
        if (connection != null) {
            IO.println("Connected to the database");

           /* UserDAO userDAO = new UserDAO(connection);
            int rowUpdated = userDAO.updateUser("7766", "admin");
            if (rowUpdated > 0) {
                IO.println("The user has been updated");
            } else {
                IO.println("No user has been updated");
            }*/
          /*  if (userDAO.deleteUser(2) > 0) {
                IO.println("Deleted user");
            } else {
                IO.println("Failed to delete user");
            }*/

           /* UserModel user = new UserModel();
            user.setUsername("RH");
            user.setPassword("1234");

            UserDAO userDAO = new UserDAO(connection);
            userDAO.insertUser(user);*/

            UserDAO userDAO = new UserDAO(connection);
            ArrayList<UserModel> users = userDAO.getAllUsers();
            for (UserModel userModel : users) {
                IO.println(userModel.toString());
            }

            connection.close();
        } else {
            IO.println("Connection Failed! Check output console");
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}