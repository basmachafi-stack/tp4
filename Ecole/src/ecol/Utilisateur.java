package ecol;

import java.io.Serializable;
import java.util.Date;

public class Utilisateur implements Serializable, Comparable<Utilisateur> {

    private int idUser;
    private String nomComplet, email;
    private Date dateNaissance;
    private static int nbUsers = 0;

    
    public static int incrIdUser() {
        nbUsers++;
        return nbUsers;
    }

    
    public String verifEmail(String email) {
        if (email.contains("@bts-kendi.ma"))
            return email;
        System.out.println("Attention email incorrect : email non ajouté");
        return null;
    }

   
    public Utilisateur(String nomComplet, String email, Date dateNaissance) {
        this.idUser = incrIdUser();
        this.nomComplet = nomComplet;
        this.dateNaissance = dateNaissance;

        String e = verifEmail(email);
        if (e != null) this.email = e;
        else {
            this.email = null;
            System.out.println("Attention email incorrect : email non ajouté");
        }
    }

    
    public static int countUsers() {
        return nbUsers;
    }

    
    @Override
    public String toString() {
        return nomComplet + " - " + email;
    }

    
    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNomComplet() { return nomComplet; }
    public void setNomComplet(String nomComplet) { this.nomComplet = nomComplet; }

    
    @Override
    public int compareTo(Utilisateur autre) {
        return this.nomComplet.compareToIgnoreCase(autre.nomComplet);
    }
}
