package cabinetavocat10.beans;

public class Utilisateur {
    private int idUtilisateur;
    private String username;
    private String password;
    private String nom;
    private String prenom;
    private String role;
    private boolean actif;

    public Utilisateur() {
        this.actif = true;
        this.role = "utilisateur";
    }

    public Utilisateur(String username, String password, String nom, String prenom, String role) {
        this.username = username;
        this.password = password;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.actif = true;
    }

    public int getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public String getNomComplet() { return nom + " " + prenom; }

    @Override
    public String toString() { return username + " (" + role + ")"; }
}