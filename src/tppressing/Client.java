/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
        this.email = null;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

    public String toString() {
        if (email == null) {
            return nom + " " + tel;
        } else {
            return nom + " " + tel + " " + email;
        }
    }

    // retourne la ligne a ecrire dans le fichier des clients : nom : tel (: email)
    public String versFichier() {
        if (email == null) {
            return nom + " : " + tel;
        } else {
            return nom + " : " + tel + " : " + email;
        }
    }

    // retourne true si ce client doit etre place apres l'autre dans le tableau
    
    public boolean placerApres(Client autre) {
        if (nom.compareTo(autre.nom) > 0) {
            return true;
        }
        if (nom.compareTo(autre.nom) == 0 && tel.compareTo(autre.tel) > 0) {
            return true;
        }
        return false;
    }
}
