import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseHandle{
    String URL = "jdbc:mysql://localhost:3307/hello?useSSL=false&allowPublicKeyRetrieval=true";
    String USER = "root";
    String PASS = "root";
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public boolean isDuplicate(String name, String email, String phone) {
        String sql = "SELECT COUNT(*) FROM Persons WHERE name = ? AND email = ? AND phone = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // Nếu đếm > 0 nghĩa là đã có
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean insertPerson(Person person) {
        String sql = "INSERT INTO Persons (name, age, email, phone, gender) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, person.name);
            pstmt.setInt(2, Integer.parseInt(person.age));
            pstmt.setString(3, person.email);
            pstmt.setString(4, person.phone);
            pstmt.setInt(5, Integer.parseInt(person.gender));

            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi Insert DB: " + e.getMessage());
            return false;
        }
    }
}