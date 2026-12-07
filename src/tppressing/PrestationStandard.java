/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    public String toString() {
        return "Standard, " + super.toString();
    }

    // le detachage est inclus (3eme ligne du tableau des tarifs)
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][colonne()];
    }

    // le repassage est toujours inclus (4eme ligne du tableau des tarifs)
    public double repassage(double[][] tabTarifs) {
        return tabTarifs[3][colonne()];
    }
}
