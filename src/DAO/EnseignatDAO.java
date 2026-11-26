package DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Config.Connexion;
import model.Enseignat;

public class EnseignatDAO {

        public void sauvegarder(Enseignat e) {
            String sql = "INSERT INTO enseigant(nom ,prenom,matiere) VALUES (?,?,?)";

            try (
                    Connection cn = Connexion.ouvrir();
                    PreparedStatement ps = cn.prepareStatement(sql);
            ) {
                ps.setString(1, e.getNom());
                ps.setString(2, e.getPrenom());
                ps.setString(3, e.getMatiere());
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur de connexion: " + ex.getMessage());
            }

        }
    }


