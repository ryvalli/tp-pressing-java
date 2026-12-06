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

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = null;
    }

    public LocalDateTime getDateD() {
        return dateD;
    }

    public String toString() {
        String ch = "Depot n." + num + " : " + client + " - " + prest + " - " + prix + " euros - depose le " + dateD;
        if (dateR == null) {
            ch = ch + " - pas encore recupere";
        } else {
            ch = ch + " - recupere le " + dateR;
        }
        return ch;
    }
}
