import java.sql.*;

public class Main {

    public static void main(String[] args) {

        try {
            // Initialize H2 in-memory database connection with default credentials (sa/empty password)
            String url = "jdbc:h2:mem:testdb";
            Connection connection = DriverManager.getConnection(url, "sa", "");
            Statement statement = connection.createStatement();

            // Create users table
            statement.execute("CREATE TABLE users (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(40), age INT)");

            // Insert values
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO users (name, age) VALUES (?, ?)");
            preparedStatement.setString(1, "Mario");
            preparedStatement.setInt(2, 21);
            preparedStatement.executeUpdate();

            preparedStatement.setString(1, "Thomas");
            preparedStatement.setInt(2, 22);
            preparedStatement.executeUpdate();

            preparedStatement.setString(1, "Julia");
            preparedStatement.setInt(2, 30);
            preparedStatement.executeUpdate();

            // Query the database and print all users' information (name and age)
            ResultSet resultSet = statement.executeQuery("SELECT * FROM users");
            while (resultSet.next()) {
                System.out.println(resultSet.getString("name") + " " + resultSet.getInt("age") + "\n");
            }

            // Clean up database resources to prevent memory leaks
            resultSet.close();
            preparedStatement.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            // Print any SQL errors that occur during execution
            System.out.println("Error: " + e.getMessage());
        }

    }
}
