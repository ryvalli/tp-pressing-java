/* Sellam Jérémi et Pinet Tom
 * Groupe CA
 * 17/11/2026
 * TP Pressing
 */
package tppressing;

// classe abstraite : une prestation est toujours express, standard ou intensive,
// on ne cree donc jamais d'objet de la classe Prestation elle-meme
public abstract class Prestation {

    private char categorie; // A, B ou C

    // pas abstrait : un constructeur ne peut pas etre abstrait,
    // il sert aux sous-classes (super(categorie))
    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    // pas abstraite : la categorie est la meme pour toutes les prestations
    public char getCategorie() {
        return categorie;
    }

    // pas abstraite : partie commune (la categorie), completee par les sous-classes
    public String toString() {
        return categorie + "";
    }

    // pas abstraite : le numero de colonne se calcule pareil pour toutes les prestations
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

    // pas abstraite : le lavage est dans toutes les prestations, au meme tarif
    // (seule l'intensive le redefinit pour la majoration)
    // prix du lavage (1ere ligne du tableau des tarifs)
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][colonne()];
    }

    // pas abstraite : le sechage est dans toutes les prestations, au meme tarif
    // prix du sechage (2eme ligne du tableau des tarifs)
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][colonne()];
    }

    // pas abstraite : par defaut il n'y a pas de detachage (cas de l'express),
    // seules la standard et l'intensive la redefinissent
    // prix du detachage : pas de detachage dans une prestation de base
    public double detachage(double[][] tabTarifs) {
        return 0;
    }

    // abstraite : le repassage depend de la sorte de prestation (au choix du client
    // dans l'express, toujours inclus dans la standard et l'intensive),
    // on ne peut pas l'ecrire ici et chaque sous-classe doit le definir
    public abstract double repassage(double[][] tabTarifs);

    // pas abstraite : le prix total est toujours la somme des prix des phases
    // les sous-classes redefinissent les phases, pas cette methode
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs) + repassage(tabTarifs);
    }

    // pas abstraite : partie commune (la categorie), completee par l'express
    // (repassage) et l'intensive (type de tache)
    // retourne les informations a ecrire dans le fichier des depots
    public String versFichier() {
        return categorie + "";
    }
}
