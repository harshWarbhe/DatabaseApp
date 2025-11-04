package JDBCPackage;

import java.io.FileInputStream;
import java.util.HashMap;

public class SQLInjectionn {
    public static  void main(String[] args) {
        int id = 0;

        //String query = "select * from employee where id = ?";

        String sql = "select * from employee where emp_id = '"+id+"'";


        long s = System.currentTimeMillis();

        for (double i = 0; i < 1000; i++) {
            System.out.println(i);
        }


        //FileInputStream fis = new FileInputStream();

        long d = System.currentTimeMillis()-s;
        System.out.println(d);


        HashMap<Integer, String> map = new HashMap<>();
        map.put(1,"harsh");
        map.put(2,"");
        map.put(3,"harsh");

        System.out.println(map.get(1).hashCode());
        System.out.println(map.get(2).hashCode());




    }
}
