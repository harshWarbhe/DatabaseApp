package JDBCPackage;

import java.sql.Connection;

public class UtilityJava
{
    public static void main(String[] args) {

        Connection connection = null;

        try{
            connection = DBUtil.getConnection();

        }
        catch (Exception e){
            e.printStackTrace();

        }
    }
}
