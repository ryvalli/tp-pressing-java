/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 * Rôle du programme : gérer les activités d'un pressing
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;

public class Tppressing {

    // programme principal : charge les fichiers, affiche le menu, sauvegarde en quittant
    public static void main(String[] args) throws IOException {

        // Creation de l'etablissement avec les tarifs de l'enonce
        // tableau des tarifs (lignes : lavage, sechage, detachage, repassage ; colonnes : A, B, C)
        double[][] tarifs = {
            {8, 12, 14},
            {4, 4.20, 4.40},
            {3, 4.50, 5.25},
            {5, 5, 8}
        };
        Etablissement e = new Etablissement("Pressing EPF", tarifs);

        // Chargement des fichiers texte (les clients d'abord, les depots en ont besoin)
        e.depuisFichierClients();
        e.depuisFichierDepots();

        // Menu
        int choix = -1;
        while (choix != 0) {
            System.out.println();
            System.out.println("----- MENU -----");
            System.out.println("1 : deposer des vetements");
            System.out.println("2 : recuperer des vetements");
            System.out.println("3 : lister les depots d'une date");
            System.out.println("4 : lister les depots d'un client entre deux dates");
            System.out.println("5 : afficher l'etablissement");
            System.out.println("0 : quitter (et sauvegarder)");
            choix = Etablissement.lireEntier(0, 5);

            if (choix == 1) {
                e.deposer();
            }
            if (choix == 2) {
                e.retirer();
            }
            if (choix == 3) {
                System.out.println("Date (aaaa-mm-jj) :");
                LocalDate date = LocalDate.parse(Etablissement.sc.nextLine());
                e.lister(date);
            }
            if (choix == 4) {
                System.out.println("Nom du client :");
                String nom = Etablissement.sc.nextLine();
                System.out.println("Telephone du client :");
                String tel = Etablissement.sc.nextLine();
                System.out.println("Date de debut (aaaa-mm-jj) :");
                LocalDate dateDeb = LocalDate.parse(Etablissement.sc.nextLine());
                System.out.println("Date de fin (aaaa-mm-jj) :");
                LocalDate dateFin = LocalDate.parse(Etablissement.sc.nextLine());
                e.lister(nom, tel, dateDeb, dateFin);
            }
            if (choix == 5) {
                e.afficher();
            }
        }

        // Sauvegarde dans les fichiers texte avant de quitter
        e.versFichierClients();
        e.versFichierDepots();
        System.out.println("Clients et depots sauvegardes. Au revoir !");
    }
}
