/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

public class Prestation {

    private char categorie; // A, B ou C

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    public char getCategorie() {
        return categorie;
    }

    public String toString() {
        return categorie + "";
    }

    // numero de la colonne du tableau des tarifs : 0 pour A, 1 pour B, 2 pour C
    public int colonne() {
        int col = 0;
        if (categorie == 'B') {
            col = 1;
        }
        if (categorie == 'C') {
            col = 2;
        }
        return col;
    }

    // prix du lavage (1ere ligne du tableau des tarifs)
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][colonne()];
    }

    // prix du sechage (2eme ligne du tableau des tarifs)
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][colonne()];
    }

    // prix du detachage : pas de detachage dans une prestation de base
    public double detachage(double[][] tabTarifs) {
        return 0;
    }

    // prix du repassage : pas de repassage dans une prestation de base
    public double repassage(double[][] tabTarifs) {
        return 0;
    }

    // prix total = somme des prix des phases
    // les sous-classes redefinissent les phases, pas cette methode
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs) + repassage(tabTarifs);
    }
}
