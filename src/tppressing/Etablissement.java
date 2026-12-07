/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

import java.time.LocalDateTime;

public class Etablissement {

    private String nom;               // nom de l'etablissement
    private int nbreClients;          // nombre de clients
    private int nbreDepots;           // nombre de depots effectues
    private Client[] tabClients;      // tableau des clients
    private Depot[] tabDepots;        // tableau des depots
    private double[][] tabTarifs;     // tableau des tarifs
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 1000;

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Etablissement : " + nom);
        System.out.println("Tarifs :          A       B       C");
        String[] phases = {"lavage   ", "sechage  ", "detachage", "repassage"};
        for (int i = 0; i < 4; i++) {
            System.out.print("  " + phases[i]);
            for (int j = 0; j < 3; j++) {
                System.out.print("   " + tabTarifs[i][j]);
            }
            System.out.println();
        }
        System.out.println(nbreClients + " client(s) :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println("  " + tabClients[i]);
        }
        System.out.println(nbreDepots + " depot(s) :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println("  " + tabDepots[i]);
        }
    }

    // ajoute un client avec nom et telephone, et le retourne
    public Client ajouter(String nom, String tel) {
        Client c = new Client(nom, tel);
        placerClient(c);
        return c;
    }

    // ajoute un client avec nom, telephone et email, et le retourne
    public Client ajouter(String nom, String tel, String email) {
        Client c = new Client(nom, tel, email);
        placerClient(c);
        return c;
    }

    // ajoute le client c a sa place dans le tableau
    
    private void placerClient(Client c) {
        if (nbreClients < MAX_CLIENTS) {
            int i = nbreClients;
            while (i > 0 && tabClients[i - 1].placerApres(c)) {
                tabClients[i] = tabClients[i - 1];
                i--;
            }
            tabClients[i] = c;
            nbreClients++;
        } else {
            System.out.println("Tableau des clients plein : client non ajoute");
        }
    }

    // retourne le client qui a ce nom et ce telephone, ou null s'il n'existe pas
    public Client rechercher(String nom, String tel) {
        int i = 0;
        while (i < nbreClients && !(tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel))) {
            i++;
        }
        if (i < nbreClients) {
            return tabClients[i];
        } else {
            return null;
        }
    }

    // ajoute un depot pour une prestation express et retourne son prix
    public double ajouter(Client client, char categorie, boolean repassage) {
        PrestationExpress p = new PrestationExpress(categorie, repassage);
        return ajouterDepot(client, p);
    }

    // ajoute un depot pour une prestation standard et retourne son prix
    public double ajouter(Client client, char categorie) {
        PrestationStandard p = new PrestationStandard(categorie);
        return ajouterDepot(client, p);
    }

    // ajoute un depot pour une prestation intensive et retourne son prix
    public double ajouter(Client client, char categorie, int typeTache) {
        PrestationIntensive p = new PrestationIntensive(categorie, typeTache);
        return ajouterDepot(client, p);
    }

    // calcule le prix, cree le depot (numero et date automatiques)
    // et le range dans le tableau des depots ; retourne le prix
    private double ajouterDepot(Client client, Prestation p) {
        double prix = p.nettoyage(tabTarifs);
        Depot d = new Depot(nbreDepots + 1, client, p, prix, LocalDateTime.now());
        placerDepot(d);
        return prix;
    }

    // ajoute le depot d a sa place dans le tableau (du plus ancien au plus recent)
    private void placerDepot(Depot d) {
        if (nbreDepots < MAX_DEPOTS) {
            int i = nbreDepots;
            while (i > 0 && tabDepots[i - 1].getDateD().isAfter(d.getDateD())) {
                tabDepots[i] = tabDepots[i - 1];
                i--;
            }
            tabDepots[i] = d;
            nbreDepots++;
        } else {
            System.out.println("Tableau des depots plein : depot non ajoute");
        }
    }
}
