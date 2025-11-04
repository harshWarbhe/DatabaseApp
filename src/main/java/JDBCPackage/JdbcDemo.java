package JDBCPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcDemo {
    public static void main(String[] args) {
        System.out.println("Hello World");

        String url = "jdbc:mysql://localhost:3306/JavaFS";
        String user = "root";
        String password = "Admin123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);

            Statement stmt = conn.createStatement();

            String query = "select * from employeee";
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("empid");
                //int id = rs.getInt(1);

                String name = rs.getString("ename");
                double salary = rs.getDouble("salary");

                System.out.println(id + "\t" + name + "\t" + salary);

                //System.out.println("id: "+id + "\t" +"name: "+ name + "\t" +"salary: "+ salary);
            }

            rs.close();
            stmt.close();
            conn.close();


        }catch (Exception e){
            e.printStackTrace();
        }


    }


}
