
package ma.ensa.model;

import java.io.Serializable;

public class ReservationSerializable implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int idUtilisateur;
    private int idSalle;
    private String date;
    private String heureDebut;
    private String heureFin;
    private String motif;

    public ReservationSerializable(
            int id,
            int idUtilisateur,
            int idSalle,
            String date,
            String heureDebut,
            String heureFin,
            String motif) {

        this.id = id;
        this.idUtilisateur = idUtilisateur;
        this.idSalle = idSalle;
        this.date = date;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.motif = motif;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", utilisateur=" + idUtilisateur +
                ", salle=" + idSalle +
                ", date='" + date + '\'' +
                ", debut='" + heureDebut + '\'' +
                ", fin='" + heureFin + '\'' +
                ", motif='" + motif + '\'' +
                '}';
    }
}
