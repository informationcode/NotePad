package DatebaseConnectionJDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    private static final String sqlUrl = "jdbc:mysql://localhost:3306/notepad";
    private static final String sqlName = "root";
    private static final String sqlPassword = "root";

    public static Connection getConnection(){
        Connection conn=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn= DriverManager.getConnection(sqlUrl,sqlName,sqlPassword); }
        catch (Exception e){
            e.printStackTrace(); }

        return conn; }
}