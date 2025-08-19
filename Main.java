import config.DatabaseConfig;
import dao.UserDAO;
import model.User;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Initialize database
            DatabaseConfig.initializeDatabase();
            
            // Create UserDAO instance
            UserDAO userDAO = new UserDAO();
            
            // Create users table
            userDAO.createUsersTable();
            
            // Insert sample users
            User user1 = new User("John Doe", "john@example.com");
            User user2 = new User("Jane Smith", "jane@example.com");
            
            userDAO.insertUser(user1);
            userDAO.insertUser(user2);
            
            // Fetch and display all users
            System.out.println("\nAll Users:");
            List<User> users = userDAO.getAllUsers();
            users.forEach(System.out::println);
            
            // Demonstrate update
            if (!users.isEmpty()) {
                User userToUpdate = users.get(0);
                userToUpdate.setEmail("john.doe@updated.com");
                userDAO.updateUser(userToUpdate);
                
                // Show updated user
                System.out.println("\nUpdated User:");
                User updatedUser = userDAO.getUserById(userToUpdate.getId());
                System.out.println(updatedUser);
                
                // Demonstrate delete
                userDAO.deleteUser(users.get(1).getId());
                
                // Show remaining users
                System.out.println("\nRemaining Users:");
                userDAO.getAllUsers().forEach(System.out::println);
            }
            
        } catch (SQLException e) {
            System.err.println("Database operation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
