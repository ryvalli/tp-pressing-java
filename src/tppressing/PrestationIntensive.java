/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

public class PrestationIntensive extends PrestationStandard {

    private int typeTache; // 1 : sueur, 2 : vin, 3 : graisse, 4 : encre
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};

    // constructeur : categorie du vetement et type de tache
    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    // retourne la description de la prestation intensive (tache et majoration)
    public String toString() {
        String tache = "";
        if (typeTache == 1) {
            tache = "sueur";
        }
        if (typeTache == 2) {
            tache = "vin";
        }
        if (typeTache == 3) {
            tache = "graisse";
        }
        if (typeTache == 4) {
            tache = "encre";
        }
        return "Intensive, " + getCategorie() + ", tache de " + tache
                + " (majoration " + (int) (MAJORATIONS[typeTache - 1] * 100) + "%)";
    }

    // retourne categorie : type de tache pour le fichier des depots
    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }

    // lavage majore selon le type de tache
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    // detachage majore selon le type de tache
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
}
