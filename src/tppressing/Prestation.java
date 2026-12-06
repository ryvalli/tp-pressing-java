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
}
