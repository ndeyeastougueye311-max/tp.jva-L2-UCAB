package confige;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Connexion {
    private  static  String  URL = "jdbc:mysdl://localhost:3306/banque";
    private static  String usernam = "root";
    private  static String password = "";

    public static Connexion ouvrir() throws SQLException {
        return  DriverManager.getConnection(URL,usernam,password);
    }


}
