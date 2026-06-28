
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverAction;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBconnection {
    static String url="jdbc:mysql://localhost:3306/jdbc_demo";
    static String user="root";
    static String password="root123";

    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(url,user,password);
        }catch(Exception e){
            e.printStackTrace();

        }
          
           return null ;

        }
    }
    
    



    

