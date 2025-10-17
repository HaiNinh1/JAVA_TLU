import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class DatabaseConnection {
    private Connection connection;
    private Properties properties;

    public DatabaseConnection() {
        try {
            // Load properties
            properties = new Properties();
            FileInputStream input = new FileInputStream("database.properties");
            properties.load(input);
            input.close();

            // Load PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // Create connection string
            String server = properties.getProperty("db.server");
            String port = properties.getProperty("db.port");
            String database = properties.getProperty("db.database");
            String username = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            String url = "jdbc:postgresql://" + server + ":" + port + "/" + database;

            // Connect to database
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to PostgreSQL database!");

        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found!");
            System.err.println("Please add postgresql-xx.x.x.jar to the lib folder");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Failed to load database.properties file!");
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    // Create table if not exists
    public void createTableIfNotExists() {
        try {
            if (connection != null) {
                Statement statement = connection.createStatement();
                String sql = "CREATE TABLE IF NOT EXISTS tbKhachhang (" +
                        "SoTK VARCHAR(15) PRIMARY KEY, " +
                        "Hoten VARCHAR(100) NOT NULL, " +
                        "Gt VARCHAR(5), " +
                        "Diachi VARCHAR(100), " +
                        "Sodu NUMERIC(15, 2))";
                statement.executeUpdate(sql);
                System.out.println("Table tbKhachhang created or already exists");
                statement.close();
            }
        } catch (SQLException e) {
            System.err.println("Error creating table!");
            e.printStackTrace();
        }
    }

    // Insert customer
    public boolean insertKhachHang(Khachhang kh) {
        if (connection == null) {
            System.err.println("No database connection!");
            return false;
        }

        try {
            String sql = "INSERT INTO tbKhachhang (SoTK, Hoten, Gt, Diachi, Sodu) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, kh.getSoTaiKhoan());
            statement.setString(2, kh.getHoTen());
            statement.setString(3, kh.getGioiTinh());
            statement.setString(4, kh.getDiaChi());
            statement.setString(5, kh.getSoDu());

            int rowsInserted = statement.executeUpdate();
            statement.close();

            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting customer!");
            e.printStackTrace();
            return false;
        }
    }

    // Get all customers
    public List<Khachhang> getAllKhachHang() {
        List<Khachhang> list = new ArrayList<>();

        if (connection == null) {
            // Return dummy data if no connection
            list.add(new Khachhang("Nguyễn Văn A", "Nam", "100001", "Hà Nội", "15000000.00"));
            list.add(new Khachhang("Trần Thị B", "Nữ", "100002", "Hải Phòng", "5000000.50"));
            return list;
        }

        try {
            String sql = "SELECT * FROM tbKhachhang";
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql);

            while (result.next()) {
                String hoTen = result.getString("Hoten");
                String gioiTinh = result.getString("Gt");
                String soTaiKhoan = result.getString("SoTK");
                String diaChi = result.getString("Diachi");
                String soDu = result.getString("Sodu");

                Khachhang kh = new Khachhang(hoTen, gioiTinh, soTaiKhoan, diaChi, soDu);
                list.add(kh);
            }

            result.close();
            statement.close();

        } catch (SQLException e) {
            System.err.println("Error retrieving customers!");
            e.printStackTrace();
        }

        return list;
    }

    // Update customer
    public boolean updateKhachHang(Khachhang kh) {
        if (connection == null) {
            System.err.println("No database connection!");
            return false;
        }

        try {
            String sql = "UPDATE tbKhachhang SET Hoten = ?, Gt = ?, Diachi = ?, Sodu = ? WHERE SoTK = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, kh.getHoTen());
            statement.setString(2, kh.getGioiTinh());
            statement.setString(3, kh.getDiaChi());
            statement.setString(4, kh.getSoDu());
            statement.setString(5, kh.getSoTaiKhoan());

            int rowsUpdated = statement.executeUpdate();
            statement.close();

            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Error updating customer!");
            e.printStackTrace();
            return false;
        }
    }

    // Delete customer
    public boolean deleteKhachHang(String soTaiKhoan) {
        if (connection == null) {
            System.err.println("No database connection!");
            return false;
        }

        try {
            String sql = "DELETE FROM tbKhachhang WHERE SoTK = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, soTaiKhoan);

            int rowsDeleted = statement.executeUpdate();
            statement.close();

            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting customer!");
            e.printStackTrace();
            return false;
        }
    }

    // Close connection
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed");
            } catch (SQLException e) {
                System.err.println("Error closing connection!");
                e.printStackTrace();
            }
        }
    }
}
