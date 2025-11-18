package ecol;

import java.io.Serializable;
import java.util.Date;

public class Enseignant extends Employe implements Serializable {

    private String discipline;
    private int nbHeure;

    
    public Enseignant(String discipline, int nbHeure, Date dateRecrutement, int ppr,
                      String nomComplet, String email, Date dateNaissance) {

        super(dateRecrutement, ppr, nomComplet, email, dateNaissance);
        this.discipline = discipline;
        this.nbHeure = nbHeure;
    }

    
    public boolean isOfTheSameClassAs(Object o) {
        return this.getClass().equals(o.getClass());
    }

    
    public void afficher() {
        System.out.println(this.toString());
    }

   
    @Override
    public String toString() {
        return super.toString() +
                " - Discipline: " + discipline +
                " - Nb heures: " + nbHeure;
    }
}
