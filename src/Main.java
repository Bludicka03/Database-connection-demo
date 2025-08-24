import dao.JdbcDaoImpl;
import model.User;


public class Main {
    public static void main(String[] args) {
        User u = new JdbcDaoImpl().getUser(1);
        System.out.println("User ID: " + u.getUser_id());
        System.out.println("User Name: " + u.getName());
        System.out.println("User Email: " + u.getEmail());
    }
}
