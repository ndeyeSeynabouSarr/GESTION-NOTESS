import Config.Connexion;
import model.Enseignat;
import model.Etudiant;
import model.Note;
import model.Personne;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//import java.ut
public class Main {
    public ArrayList<Enseignat> enseignats = new ArrayList<>();
    public ArrayList<Etudiant> etudiants = new ArrayList<>();
    public ArrayList<Personne> personnes= new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void main() {
        int choix;
        do {
            affichageMenu();
            switch (choix = Integer.parseInt(sc.nextLine())) {
                case 1:
                    saisieEnseignat();
                    break;
                case 2:
                    saisieEtudiant();
                    break;
                case 3:
                    afficherEnseignat();
                    break;
                case 4:
                    afficherEtudiant();
                    break;
                case 5:
                    rechercherEtudiant();
                    break;
                case 6:
                    rechercherEnseignant();
                    break;
                case 7:
                    saisieNote();
                    break;
                case 8:
                    generBulletin();
                    break;
                case 9:
                    modifierEtudiant();
                    break;
                case 10:
                    modifierEnseignat();
                    break;
                case 11:
                    afficherAnnuaire();
                    break;
                case 0:
                    System.out.println("Bye Bye !!!!!!!!");
                    break;
                default:
                    System.out.println("Merci d'avoire choisi notre application !!!");
            }
        } while (choix != 0);
    }

    // 1- Affichage du Menu
    public void affichageMenu() {
        //  System.out.println("\t\t======================= Bienvenue Sur Notre Application =======================\n");
        System.out.println("======================== Menu de L'Application ========================");
        System.out.println("1. Saisir Enseignat");
        System.out.println("2. Saisir Etudiant");
        System.out.println("3. Afficher Enseignat");
        System.out.println("4. Afficher Etudiant");
        System.out.println("5. Rechercher Etudiant Par Matricul");
        System.out.println("6. Rechercher Enseingat Par Nom");
        System.out.println("7. Ajout des Notes");
        System.out.println("8. Genere Bulletin");
        System.out.println("9. Modifier Etudiant");
        System.out.println("10.Modifier Enseingat");
        System.out.println("11. Afficher annuaire");
        System.out.println("0. Quitter");
        System.out.println("================================================");
        System.out.print(" votre Choix : ");
    }

    // 2- Saisie de Enseignat
    public void saisieEnseignat() {
        Scanner sc = new Scanner(System.in);
        String nom, prenom, matiere;
        int coninuer = 0;
        System.out.println("------------------ Saisi Enseignat ------------------");
        do {
            System.out.print("Nom : ");
            nom = sc.nextLine();
            System.out.print("Prenom : ");
            prenom = sc.nextLine();
            System.out.print("Matiere : ");
            matiere = sc.nextLine();
            Enseignat ens1 = new Enseignat(nom, prenom, matiere);
//            enseignats.add(ens1);
//            personnes.add(ens1);
            ens1.sauvegarder();
            System.out.println("Enseignat Ajoute");
            System.out.println(" Cliquer 1 pour continuer 0 pour Quitter");
            coninuer = Integer.parseInt(sc.nextLine());

        } while (coninuer == 1);
        System.out.println("_____________ FIN SAISE ENSEIGNAT _____________\n");
    }
    // 3- Saisie de Etudiant

    public void saisieEtudiant() {
        String matricul, nom, prenom;
        int coninuer = 0;
        System.out.println("------------------ Saisi Etudiant ------------------");
        do {
            System.out.print("Matricul : ");
            matricul = sc.nextLine();
            System.out.print("Nom : ");
            nom = sc.nextLine();
            System.out.print("Prenom : ");
            prenom = sc.nextLine();
            Etudiant e1 = new Etudiant(matricul, nom, prenom);
//            etudiants.add(e1);
//            personnes.add(e1);
            e1.sauvegarder();
            System.out.println("Etudiant Ajoute");
            System.out.println(" Cliquer 1 pour continuer 0 pour Quitter");
            coninuer = Integer.parseInt(sc.nextLine());

        } while (coninuer == 1);
        System.out.println("_____________ FIN SAISE Etudiant _____________\n");
    }
    // 4- Affichage de Enseignat

    public void afficherEnseignat() {
        System.out.println("--------------------- AFFICHAGE ENSEIGNAT ---------------------\n ");
        String sql = "select * from enseignat";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            {

                while (rs.next()) {
                    String nom = rs.getString("nom");
                    String prenom = rs.getString("prenom");
                    String matiere = rs.getString("matiere");
                    Enseignat e = new Enseignat(nom, prenom, matiere);
                    enseignats.add(e);
                }
            }
        }catch(SQLException ex){
            System.out.println("Erreur!!!!!!!!!!");

        }
        if (enseignats.isEmpty()) {
            System.out.println("Aucun Enseignant !!!!!!!!!");
        } else {
            for (Enseignat e : enseignats) {
                System.out.println(e);
            }
            System.out.println("_____________ FIN AFFICHAGE ENSEIGNAT _____________\n");
        }
    }
    // 5- Affichage de Etudiant

    public void afficherEtudiant() {
        System.out.println("--------------------- AFFICHAGE ETUDIANT ---------------------\n ");
        String sql = "select * from etudiant";
                try(Connection cn = Connexion.ouvrir();
                    PreparedStatement ps = cn.prepareStatement(sql)) {
                    ResultSet rs = ps.executeQuery();
                    {

                        while (rs.next()) {
                            String nom = rs.getString("nom");
                            String prenom = rs.getString("prenom");
                            String matricul = rs.getString("matricul");
                            Etudiant e = new Etudiant(nom, prenom, matricul);
                            etudiants.add(e);
                        }
                    }
                }catch(SQLException ex){
                        System.out.println("Erreur!!!!!!!!!!");

                        }
        if (etudiants.isEmpty()) {
            System.out.println("Aucun Etudiant !!!!!!!!!!!!");
        } else {
            for (Etudiant etudiant : etudiants) {
                System.out.println(etudiant);
            }
            System.out.println("_____________ FIN  AFFICHAGE ETUDIANT _____________\n");
        }
    }

    // 6- Recherche Etudiant par son matricule
    public Etudiant rechercherParMatricul(String matricul) {
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getMatricul().equals(matricul)) {
                return etudiant;
            }
        }
        return null;
    }

    // 6- Recherche Etudiant
    public void rechercherEtudiant() {
        System.out.print("Matricul à rechercher : ");
        String matricul = sc.nextLine();

        Etudiant e = rechercherParMatricul(matricul);
        if (e == null) {
            System.out.println("Il n'existe pas d'étudiant avec le matricule " + matricul);
        } else {
            System.out.println(e);
        }
        System.out.println("_____________ FIN RECHERCHE ETUDIANT _____________\n");
    }

    // 7 - saisie notes
    public void saisieNote() {
        Scanner sc = new Scanner(System.in);
        String matricul;
        String matiers;
        double valeur;
        int continuer = 0;
        System.out.print("Matricule : ");
        matricul = sc.nextLine();
        Etudiant e = rechercherParMatricul(matricul);
        if (e == null) {
            System.out.println("Etudiant introuvable");
        } else {
            do {
                System.out.print("Matier : ");
                matiers = sc.nextLine();
                System.out.print("Valeur : ");
                valeur = Double.parseDouble(sc.nextLine());
                Note n = new Note(matiers, valeur);
                e.ajoudeNotes(n);
                System.out.println("----------- Note Ajoutee -----------");
                System.out.println(" Cliquer 1 pour continuer 0 pour Quitter");
                continuer = Integer.parseInt(sc.nextLine());
            } while (continuer == 1);
            System.out.println("_____________ FIN SAISE NOTE _____________\n");
        }
    }

    public void generBulletin() {
        String matricul;
        System.out.print("Matricul : ");
        matricul = sc.nextLine();
        Etudiant e = rechercherParMatricul(matricul);
        if (e == null) {
            System.out.println("imposible de genere le bulletin : " + matricul + " inexistante ");
        } else {
            e.affichageBulletin();
        }

    }

    // rechercher Enseignnt par nom
    public Enseignat rechercherEnseignatParNom(String nom) {
        for (Enseignat enseignat : enseignats) {
            if (enseignat.getNom().equals(nom)) {
                return enseignat;
            }
        }
        return null;
    }

    // rechercher Enseignant
    public void rechercherEnseignant() {
        System.out.print("Nom à rechercher : ");
        String nom = sc.nextLine();

        Enseignat enseignat = rechercherEnseignatParNom(nom);
        if (enseignat == null) {
            System.out.println("Il n'existe pas d'enseignat avec le nom " + nom);
        } else {
            System.out.println(enseignat);
        }
        System.out.println("_____________ FIN RECHERCHE Enseignant _____________\n");
    }
// Modificattion de Etudiant
    public void modifierEtudiant() {
        int continuer = 0;
        String nouveauPrenom, nouveauNom;
        double nouveauMatricule;
        System.out.print("Matricule à rechercher : ");
        String matricule = sc.nextLine();
        Etudiant e = rechercherParMatricul(matricule);
        if (e == null) {
            System.out.println(matricule + " est inexistant");

        } else {
            do {
                e.setMatricul(matricule);
//                System.out.print("donnez le nouveau Matricule : ");
//                nouveauMatricule =Double.parseDouble(sc.nextLine());
                System.out.print("donnez le nouveau nom : ");
                nouveauNom = sc.nextLine();
                System.out.print("donnez le nouveau prenom : ");
                nouveauPrenom = sc.nextLine();
                e.setNom(nouveauPrenom);
                e.setPrenom(nouveauNom);
//                e.setMatricul(nouveauMatricule);
                System.out.println("Etudiant modifer avec succes !!!");
                System.out.println(e);
                System.out.println(" Cliquer 1 pour continuer 0 pour Quitter");
                continuer = Integer.parseInt(sc.nextLine());
            } while (continuer == 1);
        }
    }
// Modifiacation de Enseignat
    public void modifierEnseignat() {
        int continuer = 0;
        String nouveauPrenom, nouveauNom, nouveauMatiere;
        System.out.print("Nom à rechercher : ");
        String nom = sc.nextLine();
        Enseignat enseignat = rechercherEnseignatParNom(nom);
        if (enseignat == null) {
            System.out.println(nom + " est inexistant");
        } else {
            do {
                System.out.print("donnez le nouveau nom : ");
                nouveauNom = sc.nextLine();
                System.out.print("donnez le nouveau prenom : ");
                nouveauPrenom = sc.nextLine();
                System.out.print("donnez le nouveau Matiere : ");
                nouveauMatiere = sc.nextLine();
                enseignat.setNom(nouveauPrenom);
                enseignat.setPrenom(nouveauNom);
                enseignat.setMatiere(nouveauMatiere);
                System.out.println("Enseignat modifer avec succes !!!");
                System.out.println(enseignat);
                System.out.println(" Cliquer 1 pour continuer 0 pour Quitter");
                continuer = Integer.parseInt(sc.nextLine());
            } while (continuer == 1);
         }
    }
    public void afficherAnnuaire(){
        for (Personne p : personnes){
            System.out.println(p);
        }
    }
}


