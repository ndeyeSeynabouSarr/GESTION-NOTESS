package model;

public class Personne {
        protected String nom;
        protected String prenom;

        public Personne(String nom, String prenom) {
            this.nom = nom;
            this.prenom = prenom;
        }

        public String nomComplet() {
            return "Prenom : " + this.prenom + " Nom : " + this.nom;
        }
    }



