package cabinetavocat10.beans;

import java.util.Date;

public class Dossier {
    private int idDossier;
    private String reference;
    private String typeDossier;
    private String titre;
    private String description;
    private Date dateOuverture;
    private Date dateCloture;
    private String statut;
    private String tribunal;
    private String juge;
    private String adversaire;
    private double fraisEstimes;
    private int idClient;
    private int idAvocat;

    public Dossier() {
        this.dateOuverture = new Date();
        this.statut = "Nouveau";
        this.fraisEstimes = 0.0;
    }

    public Dossier(String reference, String typeDossier, String titre, int idClient, int idAvocat) {
        this.reference = reference;
        this.typeDossier = typeDossier;
        this.titre = titre;
        this.idClient = idClient;
        this.idAvocat = idAvocat;
        this.dateOuverture = new Date();
        this.statut = "Nouveau";
        this.fraisEstimes = 0.0;
    }

    public int getIdDossier() { return idDossier; }
    public void setIdDossier(int idDossier) { this.idDossier = idDossier; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getTypeDossier() { return typeDossier; }
    public void setTypeDossier(String typeDossier) { this.typeDossier = typeDossier; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDateOuverture() { return dateOuverture; }
    public void setDateOuverture(Date dateOuverture) { this.dateOuverture = dateOuverture; }

    public Date getDateCloture() { return dateCloture; }
    public void setDateCloture(Date dateCloture) { this.dateCloture = dateCloture; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getTribunal() { return tribunal; }
    public void setTribunal(String tribunal) { this.tribunal = tribunal; }

    public String getJuge() { return juge; }
    public void setJuge(String juge) { this.juge = juge; }

    public String getAdversaire() { return adversaire; }
    public void setAdversaire(String adversaire) { this.adversaire = adversaire; }

    public double getFraisEstimes() { return fraisEstimes; }
    public void setFraisEstimes(double fraisEstimes) { this.fraisEstimes = fraisEstimes; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public int getIdAvocat() { return idAvocat; }
    public void setIdAvocat(int idAvocat) { this.idAvocat = idAvocat; }

    @Override
    public String toString() { return reference + " - " + titre + " (" + statut + ")"; }
}