import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {


    private static final String URL = "jdbc:mysql://localhost:3306/books";
    private static final String USER = "root";
    private static final String PASSWORD = "Your_MySQL_Password";



    public Connection getConnection() {

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ SUCCESS: Database connected perfectly!");
        }

        catch (SQLException e) {
            System.out.println("❌ ERROR: Failed to connect to the database.");
            e.printStackTrace();
        }

        return conn;
    }


    public void addBook(Book book) {

        String sql = "INSERT INTO shelf (bookname, bookprice) VALUES (?, ?)";

        Connection conn = getConnection();

        try {

            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, book.getName());
            pstmt.setInt(2, book.getPrice());


            pstmt.executeUpdate();
            System.out.println("✅ Book added successfully to the database!");


            pstmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("❌ Error adding book to the database.");
            e.printStackTrace();
        }
    }



    public void viewAllBooks () {

        String sql = "SELECT * FROM shelf";

        Connection conn = getConnection();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
/*

                rs.getInt("bookid");
                rs.getString("bookname");
                rs.getInt("bookprice");
*/
                // These lines just fetch but store in nothing below lines do both fetch and store data

                int id = rs.getInt("bookid");
                String name = rs.getString("bookname");
                int price = rs.getInt("bookprice");

                System.out.println("ID: " + id + "\t\tBook Name: " + name + "\t\t\tBook Price: " + price);
            }

            rs.close();
            pstmt.close();
            conn.close();

        }catch (SQLException e) {

            System.out.println("❌ Error retrieving books from database..... Soryy!");
            e.printStackTrace();
        }

    }


    public void deleteBook(int id) {

        String sql = "DELETE FROM shelf WHERE bookid = ?";

        Connection conn = getConnection();

        try {

            PreparedStatement pstmt = conn.prepareStatement(sql);


            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();


            if (rowsAffected > 0) {
                System.out.println("✅ Book with ID " + id + " was successfully deleted!");
            } else {
                System.out.println("⚠️ No book found with ID " + id + ".");
            }
            pstmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("❌ Error deleting the book.");
            e.printStackTrace();
        }
    }
}










































/*

    // 3. TEMPORARY MAIN METHOD FOR TESTING ONLY // Are we going to delete this ?
    public static void main(String[] args) {

        System.out.println("Testing database connection...");


        // Create an instance of our DAO
        BookDAO testDAO = new BookDAO();
        // teestDAO is an instance meaning reference variable

        // Try to get the connection
        Connection testConn = testDAO.getConnection();
        // testDAO is calling getConnection method?


        // Good practice: If we successfully connected, close it so we don't waste memory
        if (testConn != null) {

            try {
                testConn.close();
                System.out.println("Connection closed safely. Test complete.");
            }
            catch (SQLException e) {
                System.out.println("Error closing connection.");
            }

        }

    }

*/







