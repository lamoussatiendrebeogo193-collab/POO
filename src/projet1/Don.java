package projet1;

import java.time.LocalDate;

public class Don {
    private LocalDate date;
    private String typeDon; 
    private Donneur donneur;
    private Receveur receveur;

    public Don(LocalDate d, String r, Donneur donneur, Receveur i) {
        this.date = d;
        this.typeDon = r;
        this.donneur = donneur;
        this.receveur = i;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }

    public String getTypeDon() {
        return typeDon;
    }

    public Donneur getDonneur() {
        return donneur;
    }

    public Receveur getReceveur() {
        return receveur;
    }

    // Setters
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTypeDon(String typeDon) {
        this.typeDon = typeDon;
    }

    public void setDonneur(Donneur donneur) {
        this.donneur = donneur;
    }

    public void setReceveur(Receveur receveur) {
        this.receveur = receveur;
    }

    @Override
    public String toString() {
        return "Don{" +
                "date=" + date +
                ", typeDon='" + typeDon + '\'' +
                ", donneur=" + (donneur != null ? donneur.getNom() : "inconnu") +
                ", receveur=" + (receveur != null ? receveur.getNom() : "non attribué") +
                '}';
    }
}



