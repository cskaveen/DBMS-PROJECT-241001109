package hospital;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public static boolean addDoctor(String name, String specialization) {
        // Basic validation before talking to DB
        if (name == null || name.trim().isEmpty() || specialization == null || specialization.trim().isEmpty()) {
            System.out.println("❌ Doctor name or specialization cannot be empty.");
            return false;
        }

        String sql = "INSERT INTO doctors (name, specialization) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setString(2, specialization.trim());
            ps.executeUpdate();

            System.out.println("✅ Doctor added successfully!");
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> getDoctors() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getInt("doctor_id") + " - " +
                        rs.getString("name") + " (" +
                        rs.getString("specialization") + ")");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}