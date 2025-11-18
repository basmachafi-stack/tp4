package ecol;

import java.io.*;
import java.util.*;

public class GestionUtilisateurs {

    private List<Utilisateur> utilisateurs;

    
    public GestionUtilisateurs() {
        utilisateurs = new ArrayList<>();
    }

    
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateurs.add(utilisateur);
    }

    
    public void trierUtilisateurs() {
        Collections.sort(utilisateurs);
    }

    
    public void afficherUtilisateurs() {
        for (Utilisateur u : utilisateurs)
            System.out.println(u);
    }

    
    public void sauvegarderDansFichier(String nomFichier) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            oos.writeObject(utilisateurs);
        } catch (Exception e) { e.printStackTrace(); }
    }

   
    public void chargerDepuisFichier(String nomFichier) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFichier))) {
            utilisateurs = (List<Utilisateur>) ois.readObject();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
