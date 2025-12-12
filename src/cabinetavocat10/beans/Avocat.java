package cabinetavocat10.beans;

import java.util.Date;

public class Avocat {
    private int idAvocat;
    private String matricule;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private String email;
    private String bureau;
    private Date dateEmbauche;
    private double tauxHoraire;
    private boolean actif;

    public Avocat() {
        this.dateEmbauche = new Date();
        this.actif = true;
    }

    public Avocat(String matricule, String nom, String prenom, String specialite) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.dateEmbauche = new Date();
        this.actif = true;
    }

    public int getIdAvocat() { return idAvocat; }
    public void setIdAvocat(int idAvocat) { this.idAvocat = idAvocat; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBureau() { return bureau; }
    public void setBureau(String bureau) { this.bureau = bureau; }

    public Date getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(Date dateEmbauche) { this.dateEmbauche = dateEmbauche; }

    public double getTauxHoraire() { return tauxHoraire; }
    public void setTauxHoraire(double tauxHoraire) { this.tauxHoraire = tauxHoraire; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public String getNomComplet() { return nom + " " + prenom; }

    @Override
    public String toString() { return nom + " " + prenom + " (" + specialite + ")"; }
}