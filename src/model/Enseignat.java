package model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Config.Connexion;


public class Enseignat extends Personne {
        private String matiere;

        public Enseignat(String nom, String prenom, String matiere) {
            super(nom, prenom);
            this.matiere = matiere;
        }

        public Enseignat(String nom, String prenom) {
            super(nom, prenom);
        }

        public String nomComplet() {
            String var10000 = super.nomComplet();
            return var10000 + " Matiere : " + this.matiere;
        }

        public String getNom() {
            return this.nom;
        }

        public void setNom(String nom) {
            this.nom = nom;
        }

        public String getPrenom() {
            return this.prenom;
        }

        public void setPrenom(String prenom) {
            this.prenom = prenom;
        }

        public String getMatiere() {
            return this.matiere;
        }

        public void setMatiere(String matiere) {
            this.matiere = matiere;
        }

        public String toString() {
            String var10000 = this.getNom();
            return "Nom : " + var10000 + "\nPrenom : " + this.getPrenom() + "\nMatiere : " + this.getMatiere() + "\n";
        }



        public void sauvegarder() {
            String sql = "INSERT INTO enseignat(nom ,prenom,matiere) VALUES (?,?,?)";

            try (
                    Connection cn = Connexion.ouvrir();
                    PreparedStatement ps = cn.prepareStatement(sql);
            ) {
                ps.setString(1, this.nom);
                ps.setString(2, this.prenom);
                ps.setString(3, this.matiere);
                ps.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Erreur de connexion: " + ex.getMessage());
            }

        }
    }


