/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

public class PrestationExpress extends Prestation {

    private boolean repassage; // true si le vetement doit etre repasse

    // constructeur : categorie du vetement et choix du repassage
    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    // retourne la description de la prestation express
    public String toString() {
        if (repassage) {
            return "Express, " + super.toString() + ", avec repassage";
        } else {
            return "Express, " + super.toString() + ", sans repassage";
        }
    }

    // retourne categorie : repassage pour le fichier des depots
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }

    // le repassage n'est compte que si le client l'a choisi (4eme ligne du tableau)
    public double repassage(double[][] tabTarifs) {
        if (repassage) {
            return tabTarifs[3][colonne()];
        } else {
            return 0;
        }
    }
}
