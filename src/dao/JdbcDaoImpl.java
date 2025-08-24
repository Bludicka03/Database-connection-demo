package dao;

import lombok.Value;
import model.User;

import java.sql.*;

public class JdbcDaoImpl {

    private static final String DB_DRIVER = "org.postgresql.Driver";
    public static final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
    public static final String DB_USERNAME = "postgres";
    public static final String DB_PASSWORD = "admin";

    public User getUser(int userId){
        Connection connection = null;
        try {

            Class.forName(DB_DRIVER).newInstance();
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Users WHERE user_id = ?");
            preparedStatement.setInt(1, userId);
            //In case of multiple parameters:
            //preparedStatement.setInt(2, anotherParameter);

            User user = null;
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                user = new User(userId, resultSet.getString(User.class.getDeclaredFields()[1].getName()),
                        resultSet.getString(User.class.getDeclaredFields()[2].getName()));
            }

            resultSet.close();
            preparedStatement.close();

            return user;

            //Those try catch statements are crazy
        }catch (Exception e){
            throw new RuntimeException("Error while fetching user", e);
        }finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
