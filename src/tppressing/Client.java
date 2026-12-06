/*
 * Noms    : Pinet Tom, Sellam Jeremi
 * Groupe  : C
 * Rôle    : gestion d'un pressing
 * Date    : 17/11/2026
 */

package tppressing;

public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
    public String toString(){
        return " nom = "+nom  +  " tel = "+tel + " email = "+email;
    }
            

}
