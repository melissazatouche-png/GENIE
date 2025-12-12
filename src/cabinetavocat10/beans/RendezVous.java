package cabinetavocat10.beans;

import java.util.Date;

public class RendezVous {
    private int idRdv;
    private Date dateHeure;
    private String typeRdv;
    private String lieu;
    private String objet;
    private String notes;
    private String statut;
    private int idClient;
    private int idAvocat;
    private int idDossier;

    public RendezVous() {
        this.dateHeure = new Date();
        this.statut = "Planifié";
        this.typeRdv = "Consultation";
    }

    public RendezVous(Date dateHeure, String typeRdv, String objet, int idClient, int idAvocat) {
        this.dateHeure = dateHeure;
        this.typeRdv = typeRdv;
        this.objet = objet;
        this.idClient = idClient;
        this.idAvocat = idAvocat;
        this.statut = "Planifié";
    }

    public int getIdRdv() { return idRdv; }
    public void setIdRdv(int idRdv) { this.idRdv = idRdv; }

    public Date getDateHeure() { return dateHeure; }
    public void setDateHeure(Date dateHeure) { this.dateHeure = dateHeure; }

    public String getTypeRdv() { return typeRdv; }
    public void setTypeRdv(String typeRdv) { this.typeRdv = typeRdv; }

    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public String getObjet() { return objet; }
    public void setObjet(String objet) { this.objet = objet; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public int getIdAvocat() { return idAvocat; }
    public void setIdAvocat(int idAvocat) { this.idAvocat = idAvocat; }

    public int getIdDossier() { return idDossier; }
    public void setIdDossier(int idDossier) { this.idDossier = idDossier; }

    @Override
    public String toString() { return dateHeure + " - " + typeRdv + " - " + objet; }
}
