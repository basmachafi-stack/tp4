package ecol;

import java.io.Serializable;
import java.util.Date;

public class Employe extends Utilisateur implements Serializable {

    private Date dateRecrutement;
    private int ppr;

    
    public Employe(Date dateRecrutement, int ppr, String nomComplet, String email, Date dateNaissance) {
        super(nomComplet, email, dateNaissance);
        this.dateRecrutement = dateRecrutement;
        this.ppr = ppr;
    }

    
    public boolean equals(Employe e) {
        return this.getIdUser() == e.getIdUser();
    }

    
    @Override
    public int getIdUser() {
        return super.getIdUser();
    }

    
    @Override
    public String toString() {
        return super.toString() +
                " - Date Recrutement: " + dateRecrutement +
                " - PPR: " + ppr;
    }
}

