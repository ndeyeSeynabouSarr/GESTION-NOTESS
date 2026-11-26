package DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import Config.Connexion;
import model.Etudiant;

public class EtudiantDAO {

        public void sauvegarder(Etudiant e) {
            String sql = "INSERT INTO etudiant(matricul,nom ,prenom) VALUES (?,?,?)";

            try (
                    Connection cn = Connexion.ouvrir();
                    PreparedStatement ps = cn.prepareStatement(sql);
            ) {
                ps.setString(1, e.getMatricul());
                ps.setString(2, e.getNom());
                ps.setString(3, e.getPrenom());
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur: " + ex.getMessage());
            }

        }

        public ArrayList<Etudiant> liste() {
            ArrayList<Etudiant> etudiants = new ArrayList();
            String sql = "select  (matricule,nom, prenom)from etudiant";

            try (
                    Connection cn = Connexion.ouvrir();
                    PreparedStatement ps = cn.prepareStatement(sql);
            ) {
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    String matricul = rs.getString("matrucul");
                    String nom = rs.getString("nom");
                    String prenom = rs.getString("prenom");
                    Etudiant e = new Etudiant(matricul, nom, prenom);
                    etudiants.add(e);
                }
            } catch (SQLException ex) {
                System.out.println("Erreur: " + ex.getMessage());
            }

            return etudiants;
        }
    }


