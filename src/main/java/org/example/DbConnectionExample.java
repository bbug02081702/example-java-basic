package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionExample {
    private static final String DB_URL_MYSQL = "jdbc:mysql://localhost:3306/mydatabase";
    private static final String DB_URL_PG = "jdbc:postgresql://localhost:5432/mydatabase"; // Thay thế nếu dùng PostgreSQL
    private static final String USER = "root"; // Tên người dùng của bạn
    private static final String PASSWORD = "your_password"; // Mật khẩu của bạn

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Đăng ký Driver (từ Java 6 trở đi không cần gọi Class.forName trực tiếp nữa)
            // Class.forName("com.mysql.cj.jdbc.Driver"); // Cho MySQL 8+
            // Class.forName("org.postgresql.Driver"); // Cho PostgreSQL

            System.out.println("Đang cố gắng kết nối đến cơ sở dữ liệu...");
            connection = DriverManager.getConnection(DB_URL_MYSQL, USER, PASSWORD);
            // Hoặc
            // connection = DriverManager.getConnection(DB_URL_PG, USER, PASSWORD);
            System.out.println("Kết nối thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối cơ sở dữ liệu: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Đã đóng kết nối.");
            } catch (SQLException e) {
                System.err.println("Lỗi khi đóng kết nối: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Connection conn = getConnection();
        // Thực hiện các thao tác với DB ở đây
        // ...
        closeConnection(conn);
    }
}