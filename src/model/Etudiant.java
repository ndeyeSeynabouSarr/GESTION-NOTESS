package model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import Config.Connexion;


public class Etudiant extends Personne {
        private String matricul;
        private ArrayList<Note> notes = new ArrayList();

        public Etudiant(String matricul, String nom, String prenom) {
            super(nom, prenom);
            this.matricul = matricul;
        }

        public Etudiant(String nom, String prenom) {
            super(nom, prenom);
        }

        public String nomComplet() {
            String var10000 = this.matricul;
            return " matricul : " + var10000 + super.nomComplet();
        }

        public void ajoudeNotes(Note note) {
            this.notes.add(note);
        }

        public double moyenne() {
            double somme = (double)0.0F;
            if (this.notes.isEmpty()) {
                return (double)0.0F;
            } else {
                for(Note note : this.notes) {
                    somme += note.getValeur();
                }

                return somme / (double)this.notes.size();
            }
        }

        public String toString() {
            String var10000 = this.nomComplet();
            return " monJava.model.Etudiant : " + var10000 + " | Moyenne : " + this.moyenne();
        }

        public String getMatricul() {
            return this.matricul;
        }

        public void setMatricul(String matricul) {
            this.matricul = matricul;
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

        public void affichageBulletin() {
            System.out.println("*************************  Bulletin De monJava.model.Note  *************************");
            System.out.printf("* %-66s *\n", this.nomComplet().toUpperCase());
            System.out.println("**********************************************************************\n");

            for(Note n : this.notes) {
                System.out.printf("\t\t\t* %-35s *\n\n", n);
            }

            System.out.println(" Moyenne : " + this.moyenne());
            System.out.println(" Mention : " + this.mention().toUpperCase() + "\n");
            System.out.println("**********************************************************************\n");
        }

        public String mention() {
            if (this.moyenne() < (double) 10.0F) {
                return " Insuffisant";
            } else if (this.moyenne() < (double) 12.0F) {
                return " Passable";
            } else if (this.moyenne() < (double) 14.0F) {
                return " Assez Bien";
            } else if (this.moyenne() < (double) 16.0F) {
                return " Bien";
            } else {
                return this.moyenne() < (double) 18.0F ? " Tres Bien" : "Excellent";
            }


        }
            public void sauvegarder () {
                String sql = "INSERT INTO etudiant(matricul,nom ,prenom) VALUES (?,?,?)";
                try (
                        Connection cn = Connexion.ouvrir();
                        PreparedStatement ps = cn.prepareStatement(sql);
                ) {
                    ps.setString(1, this.matricul);
                    ps.setString(2, this.nom);
                    ps.setString(3, this.prenom);
                    ps.executeUpdate();
                } catch (SQLException ex) {
                    System.out.println("Erreur: " + ex.getMessage());
                }
            }
}