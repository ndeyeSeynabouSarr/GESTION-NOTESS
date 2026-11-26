package Config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

        private static final String url = "jdbc:mysql://localhost:3306/gestion_notes?servertimezone=UTC";
        public static final String ursename = "root";
        public static final String password = "";

        public static Connection ouvrir() throws SQLException {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_notes?servertimezone=UTC", "root", "");
        }
    }


