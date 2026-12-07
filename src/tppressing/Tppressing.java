/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 * Rôle du programme : gérer les activités d'un pressing
 */
package tppressing;

import java.time.LocalDateTime;

public class Tppressing {

    public static void main(String[] args) {

        //Création de 2 clients
        Client c1,c2;
        c1= new Client("Dupont","0769082325");
        System.out.println("c1="+c1);

        c2=new Client("Martin","0102030405","Martin.Bourgeois@gmail.com");
        System.out.println("c2="+c2);

        // Test de placerApres
        System.out.println("c2 apres c1 ? " + c2.placerApres(c1));
        System.out.println("c1 apres c2 ? " + c1.placerApres(c2));

        // Creation des 4 sortes de prestations
        Prestation p1 = new Prestation('A');
        PrestationExpress p2 = new PrestationExpress('A', true);
        PrestationStandard p3 = new PrestationStandard('B');
        PrestationIntensive p4 = new PrestationIntensive('C', 2);
        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);
        System.out.println("p3 = " + p3);
        System.out.println("p4 = " + p4);

        // Creation d un depot (prix a 0 pour l instant)
        Depot d1 = new Depot(1, c1, p2, 0, LocalDateTime.now());
        System.out.println("d1 = " + d1);

        // Creation de l'etablissement avec les tarifs de l'enonce
        // tableau des tarifs
        double[][] tarifs = {
            {8, 12, 14},
            {4, 4.20, 4.40},
            {3, 4.50, 5.25},
            {5, 5, 8}
        };
        Etablissement e = new Etablissement("Pressing EPF", tarifs);

        // Ajout de clients
        e.ajouter("petit", "0677777777", "george.petit@epf.fr");
        e.ajouter("dupont", "0699999999");
        e.ajouter("martin", "0688889999");
        e.ajouter("martin", "0688888888", "max.martin@epf.fr");
        e.afficher();

        // Test de rechercher
        System.out.println("Recherche martin 0688888888 : " + e.rechercher("martin", "0688888888"));
        System.out.println("Recherche durand 0600000000 : " + e.rechercher("durand", "0600000000"));

        // Test du calcul des prix (exemples du fichier de l'enonce)
        PrestationExpress p5 = new PrestationExpress('A', true);
        PrestationStandard p6 = new PrestationStandard('B');
        PrestationIntensive p7 = new PrestationIntensive('A', 1);
        System.out.println("Express A avec repassage : " + p5.nettoyage(tarifs) + " (attendu 17.00)");
        System.out.println("Standard B : " + p6.nettoyage(tarifs) + " (attendu 25.70)");
        System.out.println("Intensive A sueur : " + p7.nettoyage(tarifs) + " (attendu 21.10)");
        System.out.println("  lavage " + p7.lavage(tarifs) + ", sechage " + p7.sechage(tarifs)
                + ", detachage " + p7.detachage(tarifs) + ", repassage " + p7.repassage(tarifs));

        // Test des depots (numerotes et dates automatiquement)
        Client dupont = e.rechercher("dupont", "0699999999");
        Client martin = e.rechercher("martin", "0688888888");
        System.out.println("Depot express : " + e.ajouter(dupont, 'A', true));
        System.out.println("Depot express sans repassage : " + e.ajouter(dupont, 'C', false));
        System.out.println("Depot standard : " + e.ajouter(martin, 'B'));
        System.out.println("Depot intensif : " + e.ajouter(martin, 'C', 4));
        e.afficher();
    }
}
