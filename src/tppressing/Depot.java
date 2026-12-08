/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

import java.time.LocalDateTime;

public class Depot {

    private int num;                // numero du depot
    private Client client;          // client qui a depose le vetement
    private Prestation prest;       // prestation choisie
    private double prix;            // prix de la prestation
    private LocalDateTime dateD;    // jour et heure du depot
    private LocalDateTime dateR;    // jour et heure de recuperation

    // constructeur : nouveau depot, pas encore recupere (dateR = null)
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = null;
    }

    // constructeur utilise pour un depot lu dans le fichier, deja recupere (dateR donnee)
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD, LocalDateTime dateR) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = dateR;
    }

    // retourne le jour et l'heure du depot
    public LocalDateTime getDateD() {
        return dateD;
    }

    // retourne le jour et l'heure de recuperation (null si pas encore recupere)
    public LocalDateTime getDateR() {
        return dateR;
    }

    // retourne le client qui a fait le depot
    public Client getClient() {
        return client;
    }

    // retourne le numero du depot
    public int getNum() {
        return num;
    }

    // enregistre le jour et l'heure de recuperation du vetement
    // (sans les secondes, pour garder le format aaaa-mm-jjThh:mm du fichier)
    public void retirer() {
        dateR = LocalDateTime.parse(LocalDateTime.now().toString().substring(0, 16));
    }

    // retourne la description du depot (avec la recuperation si elle a eu lieu)
    public String toString() {
        String ch = "Depot n." + num + " : " + client + " - " + prest + " - " + prix + " euros - depose le " + dateD;
        if (dateR == null) {
            ch = ch + " - pas encore recupere";
        } else {
            ch = ch + " - recupere le " + dateR;
        }
        return ch;
    }

    // retourne les 3 lignes a ecrire dans le fichier des depots :
    // num : dateD (: dateR)
    // nom : tel
    // categorie (: repassage ou type de tache) : prix
    public String versFichier() {
        String ch = num + " : " + dateD;
        if (dateR != null) {
            ch = ch + " : " + dateR;
        }
        ch = ch + "\n" + client.getNom() + " : " + client.getTel();
        ch = ch + "\n" + prest.versFichier() + " : " + prix;
        return ch;
    }
}
