package model;

public class Note {
        String matiers;
        double valeur;

        public Note(String matiers, double valeur) {
            this.matiers = matiers;
            this.valeur = valeur;
        }

        public String getMatiers() {
            return this.matiers;
        }

        public void setMatiers(String matiers) {
            this.matiers = matiers;
        }

        public double getValeur() {
            return this.valeur;
        }

        public void setValeur(double valeur) {
            if (!(valeur < (double)0.0F) && !(valeur > (double)20.0F)) {
                this.valeur = valeur;
            } else {
                System.out.println("la valeur n'est pas valide");
                this.valeur = (double)0.0F;
            }

        }

        public String toString() {
            String var10000 = this.getMatiers();
            return var10000 + " *** " + this.getValeur();
        }
    }


