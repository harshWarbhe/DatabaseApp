package JDBCPackage;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBUtil {
    public static Connection connection = null;

    public static Connection getConnection(){
        if (connection != null){
            return connection;
        }

        try {
            Properties properties = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/db.properties");
            properties.load(fis);

            String driver = properties.getProperty("db.driver");
            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");


            Class.forName(driver);
            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Database connection established");
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return connection;

    }
}

