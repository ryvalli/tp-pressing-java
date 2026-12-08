/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Etablissement {

    private String nom;               // nom de l'etablissement
    private int nbreClients;          // nombre de clients
    private int nbreDepots;           // nombre de depots effectues
    private Client[] tabClients;      // tableau des clients
    private Depot[] tabDepots;        // tableau des depots
    private double[][] tabTarifs;     // tableau des tarifs
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 1000;
    private static final String FICH_CLIENTS = "clients.txt";   // fichier texte des clients
    private static final String FICH_DEPOTS = "depots.txt";     // fichier texte des depots
    private int numDernier;           // numero du dernier depot (pour numeroter les suivants)
    public static Scanner sc = new Scanner(System.in);   // un seul Scanner pour tout le programme

    // constructeur : etablissement sans client ni depot, avec son tableau des tarifs
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.numDernier = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    // affiche le nom, le tableau des tarifs, les clients et les depots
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
        numDernier++;
        // date et heure du moment sans les secondes (format aaaa-mm-jjThh:mm du fichier)
        Depot d = new Depot(numDernier, client, p, prix, LocalDateTime.parse(LocalDateTime.now().toString().substring(0, 16)));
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

    // ===================== 2eme partie =====================

    // lit un entier entre min et max au clavier ; on redemande tant que la saisie est fausse
    public static int lireEntier(int min, int max) {
        int x = min - 1;
        while (x < min || x > max) {
            x = sc.nextInt();
            if (x < min || x > max) {
                System.out.println("Erreur, tape un nombre entre " + min + " et " + max + " :");
            }
        }
        sc.nextLine();   // on vide la fin de ligne
        return x;
    }

    // lit la categorie du vetement (A, B ou C) ; on redemande tant que la saisie est fausse
    private char lireCategorie() {
        System.out.println("Categorie du vetement (A = leger, B = moyen, C = lourd) :");
        String ch = sc.nextLine();
        while (!ch.equals("A") && !ch.equals("B") && !ch.equals("C")) {
            System.out.println("Erreur, tape A, B ou C :");
            ch = sc.nextLine();
        }
        return ch.charAt(0);
    }

    // enregistre le depot de vetements d'un client :
    // client (ajoute s'il est nouveau), puis une ou plusieurs prestations avec leur prix
    public void deposer() {
        System.out.println("Nom du client :");
        String nomC = sc.nextLine();
        System.out.println("Telephone du client :");
        String tel = sc.nextLine();
        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Nouveau client. Adresse email (rien + Entree s'il n'y en a pas) :");
            String email = sc.nextLine();
            if (email.equals("")) {
                c = ajouter(nomC, tel);
            } else {
                c = ajouter(nomC, tel, email);
            }
        } else {
            System.out.println("Client deja connu : " + c);
        }

        int choix = -1;
        while (choix != 0) {
            System.out.println("Prestation : 1 = express, 2 = standard, 3 = intensive, 0 = fin du depot");
            choix = lireEntier(0, 3);
            if (choix != 0) {
                char categorie = lireCategorie();
                double prix = 0;
                if (choix == 1) {
                    System.out.println("Repassage ? (o = oui, n = non)");
                    String rep = sc.nextLine();
                    while (!rep.equals("o") && !rep.equals("n")) {
                        System.out.println("Erreur, tape o ou n :");
                        rep = sc.nextLine();
                    }
                    prix = ajouter(c, categorie, rep.equals("o"));
                }
                if (choix == 2) {
                    prix = ajouter(c, categorie);
                }
                if (choix == 3) {
                    System.out.println("Type de tache : 1 = sueur, 2 = vin, 3 = graisse, 4 = encre");
                    int typeTache = lireEntier(1, 4);
                    prix = ajouter(c, categorie, typeTache);
                }
                System.out.println("Prix de cette prestation : " + prix + " euros");
            }
        }
    }

    // enregistre la recuperation des vetements d'un client :
    // affiche les vetements qu'il doit recuperer, puis les marque comme recuperes
    public void retirer() {
        System.out.println("Nom du client :");
        String nomC = sc.nextLine();
        System.out.println("Telephone du client :");
        String tel = sc.nextLine();
        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Client inconnu");
        } else {
            // vetements de ce client pas encore recuperes (meme objet Client : ==)
            int nb = 0;
            for (int i = 0; i < nbreDepots; i++) {
                if (tabDepots[i].getClient() == c && tabDepots[i].getDateR() == null) {
                    System.out.println("  " + tabDepots[i]);
                    nb++;
                }
            }
            if (nb == 0) {
                System.out.println("Aucun vetement a recuperer pour ce client");
            } else {
                for (int i = 0; i < nbreDepots; i++) {
                    if (tabDepots[i].getClient() == c && tabDepots[i].getDateR() == null) {
                        tabDepots[i].retirer();
                    }
                }
                System.out.println(nb + " vetement(s) recupere(s)");
            }
        }
    }

    // affiche tous les depots effectues a la date donnee
    public void lister(LocalDate dateD) {
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate jour = tabDepots[i].getDateD().toLocalDate();
            if (!jour.isBefore(dateD) && !jour.isAfter(dateD)) {
                System.out.println("  " + tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun depot le " + dateD);
        }
    }

    // affiche tous les depots d'un client entre deux dates (incluses)
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Client c = tabDepots[i].getClient();
            LocalDate jour = tabDepots[i].getDateD().toLocalDate();
            if (c.getNom().equals(nom) && c.getTel().equals(tel)
                    && !jour.isBefore(dateDeb) && !jour.isAfter(dateFin)) {
                System.out.println("  " + tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun depot pour ce client entre le " + dateDeb + " et le " + dateFin);
        }
    }

    // sauvegarde le tableau des clients dans le fichier texte (une ligne par client)
    public void versFichierClients() throws IOException {
        FileWriter fich = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            fich.write(tabClients[i].versFichier() + "\n");
        }
        fich.close();
    }

    // charge le tableau des clients a partir du fichier texte
    // nom : tel  ou  nom : tel : email
    public void depuisFichierClients() throws IOException {
        FileReader fich = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fich);
        String ligne = br.readLine();
        while (ligne != null) {
            String[] t = ligne.split(" : ");
            if (t.length == 2) {
                ajouter(t[0], t[1]);
            } else {
                ajouter(t[0], t[1], t[2]);
            }
            ligne = br.readLine();
        }
        br.close();
        fich.close();
    }

    // sauvegarde le tableau des depots dans le fichier texte (trois lignes par depot)
    public void versFichierDepots() throws IOException {
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            fich.write(tabDepots[i].versFichier() + "\n");
        }
        fich.close();
    }

    // charge le tableau des depots a partir du fichier texte (a appeler apres les clients)
    // ligne 1 : num : dateD (: dateR)
    // ligne 2 : nom : tel
    // ligne 3 : categorie : prix (standard), categorie : true/false : prix (express)
    //           ou categorie : type de tache : prix (intensive)
    public void depuisFichierDepots() throws IOException {
        FileReader fich = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fich);
        String ligne1 = br.readLine();
        while (ligne1 != null) {
            String ligne2 = br.readLine();
            String ligne3 = br.readLine();
            String[] t1 = ligne1.split(" : ");
            String[] t2 = ligne2.split(" : ");
            String[] t3 = ligne3.split(" : ");

            // le client (normalement deja dans le fichier des clients)
            Client c = rechercher(t2[0], t2[1]);
            if (c == null) {
                c = ajouter(t2[0], t2[1]);
            }

            // la prestation : on la reconnait au nombre de morceaux de la ligne 3
            char categorie = t3[0].charAt(0);
            Prestation p;
            if (t3.length == 2) {
                p = new PrestationStandard(categorie);
            } else {
                if (t3[1].equals("true") || t3[1].equals("false")) {
                    p = new PrestationExpress(categorie, t3[1].equals("true"));
                } else {
                    p = new PrestationIntensive(categorie, Integer.parseInt(t3[1]));
                }
            }
            double prix = Double.parseDouble(t3[t3.length - 1]);

            // le depot, avec ou sans date de recuperation
            int num = Integer.parseInt(t1[0]);
            LocalDateTime dateD = LocalDateTime.parse(t1[1]);
            Depot d;
            if (t1.length == 3) {
                d = new Depot(num, c, p, prix, dateD, LocalDateTime.parse(t1[2]));
            } else {
                d = new Depot(num, c, p, prix, dateD);
            }
            placerDepot(d);
            if (num > numDernier) {
                numDernier = num;
            }
            ligne1 = br.readLine();
        }
        br.close();
        fich.close();
    }
}
