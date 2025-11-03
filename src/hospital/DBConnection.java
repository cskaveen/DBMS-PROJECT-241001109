package hospital;

import java.sql.Connection;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    private static final String USER = "root";
    private static final String PASSWORD = "csk@7777";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to Database");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    // TEST MAIN
    public static void main(String[] args) {
        getConnection();
    }
}