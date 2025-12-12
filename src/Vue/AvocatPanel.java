package vue;

import cabinetavocat10.dao.Avocatdao;
import cabinetavocat10.beans.Avocat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AvocatPanel extends JPanel {
    private JTable tableAvocats;
    private DefaultTableModel tableModel;
    private JTextField txtRecherche;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnRafraichir;
    private Avocatdao avocatDAO;
    
    public AvocatPanel() {
        avocatDAO = new Avocatdao();
        initComponents();
        chargerAvocats();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Panel supérieur
        JPanel panelHaut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        btnAjouter = new JButton("Ajouter Avocat");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnRafraichir = new JButton("Rafraîchir");
        
        panelHaut.add(btnAjouter);
        panelHaut.add(btnModifier);
        panelHaut.add(btnSupprimer);
        panelHaut.add(btnRafraichir);
        
        // Panel recherche
        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelRecherche.add(new JLabel("Recherche: "));
        txtRecherche = new JTextField(15);
        final JButton btnRechercher = new JButton("Rechercher");
        panelRecherche.add(txtRecherche);
        panelRecherche.add(btnRechercher);
        
        // Panel contrôles
        JPanel panelControles = new JPanel(new BorderLayout());
        panelControles.add(panelHaut, BorderLayout.WEST);
        panelControles.add(panelRecherche, BorderLayout.EAST);
        panelControles.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        // Tableau
        String[] colonnes = {"ID", "Matricule", "Nom", "Prénom", "Spécialité", "Téléphone", "Email", "Bureau", "Taux Horaire"};
        tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableAvocats = new JTable(tableModel);
        tableAvocats.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tableAvocats);
        
        // Ajouter au panel
        add(panelControles, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        // Écouteurs
        ajouterEcouteurs(btnRechercher);
    }
    
    private void ajouterEcouteurs(final JButton btnRechercher) {
        // Bouton Ajouter
        btnAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ouvrirFormulaireAjout();
            }
        });
        
        // Bouton Modifier - Version SIMPLIFIÉE (sans modifierAvocat)
        btnModifier.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int ligne = tableAvocats.getSelectedRow();
                if (ligne >= 0) {
                    String nom = (String) tableModel.getValueAt(ligne, 2);
                    String prenom = (String) tableModel.getValueAt(ligne, 3);
                    JOptionPane.showMessageDialog(AvocatPanel.this, 
                        "Modification de " + nom + " " + prenom + "\n" +
                        "Cette fonctionnalité sera disponible prochainement.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(AvocatPanel.this, 
                        "Veuillez sélectionner un avocat", 
                        "Avertissement", 
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Bouton Supprimer - Version SIMPLIFIÉE
        btnSupprimer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int ligne = tableAvocats.getSelectedRow();
                if (ligne >= 0) {
                    int idAvocat = (Integer) tableModel.getValueAt(ligne, 0);
                    String nom = (String) tableModel.getValueAt(ligne, 2);
                    String prenom = (String) tableModel.getValueAt(ligne, 3);
                    
                    int confirmation = JOptionPane.showConfirmDialog(
                        AvocatPanel.this,
                        "Êtes-vous sûr de vouloir supprimer l'avocat " + nom + " " + prenom + " ?",
                        "Confirmation",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    
                    if (confirmation == JOptionPane.YES_OPTION) {
                        // Méthode simple pour supprimer (si elle existe)
                        supprimerAvocatSimple(idAvocat);
                    }
                } else {
                    JOptionPane.showMessageDialog(AvocatPanel.this, 
                        "Veuillez sélectionner un avocat", 
                        "Avertissement", 
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Bouton Rafraîchir
        btnRafraichir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chargerAvocats();
            }
        });
        
        // Bouton Rechercher
        btnRechercher.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rechercherAvocatsSimple();
            }
        });
        
        // Recherche avec Entrée
        txtRecherche.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rechercherAvocatsSimple();
            }
        });
    }
    
    private void chargerAvocats() {
        // Effacer le tableau
        tableModel.setRowCount(0);
        
        try {
            // Récupérer tous les avocats
            List<Avocat> avocats = avocatDAO.getAllAvocats();
            
            // Ajouter chaque avocat au tableau
            for (Avocat avocat : avocats) {
                Object[] ligne = {
                    avocat.getIdAvocat(),
                    avocat.getMatricule(),
                    avocat.getNom(),
                    avocat.getPrenom(),
                    avocat.getSpecialite(),
                    avocat.getTelephone(),
                    avocat.getEmail(),
                    avocat.getBureau(),
                    avocat.getTauxHoraire() + " DA/h"
                };
                tableModel.addRow(ligne);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur lors du chargement des avocats: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void rechercherAvocatsSimple() {
        String recherche = txtRecherche.getText().trim();
        
        if (recherche.isEmpty()) {
            chargerAvocats();
            return;
        }
        
        // Recherche simple dans le tableau existant
        tableModel.setRowCount(0);
        List<Avocat> tousLesAvocats = avocatDAO.getAllAvocats();
        
        for (Avocat avocat : tousLesAvocats) {
            if (avocat.getNom().toLowerCase().contains(recherche.toLowerCase()) ||
                avocat.getPrenom().toLowerCase().contains(recherche.toLowerCase()) ||
                avocat.getMatricule().toLowerCase().contains(recherche.toLowerCase()) ||
                avocat.getSpecialite().toLowerCase().contains(recherche.toLowerCase())) {
                
                Object[] ligne = {
                    avocat.getIdAvocat(),
                    avocat.getMatricule(),
                    avocat.getNom(),
                    avocat.getPrenom(),
                    avocat.getSpecialite(),
                    avocat.getTelephone(),
                    avocat.getEmail(),
                    avocat.getBureau(),
                    avocat.getTauxHoraire() + " DA/h"
                };
                tableModel.addRow(ligne);
            }
        }
    }
    
    private void ouvrirFormulaireAjout() {
        // Créer une fenêtre de dialogue
        final JDialog dialog = new JDialog();
        dialog.setTitle("Nouvel Avocat");
        dialog.setModal(true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        
        // Créer le formulaire
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        final JTextField champMatricule = new JTextField();
        final JTextField champNom = new JTextField();
        final JTextField champPrenom = new JTextField();
        final JTextField champSpecialite = new JTextField();
        final JTextField champTelephone = new JTextField();
        final JTextField champEmail = new JTextField();
        final JTextField champTauxHoraire = new JTextField("0.0");
        
        formPanel.add(new JLabel("Matricule:"));
        formPanel.add(champMatricule);
        formPanel.add(new JLabel("Nom:"));
        formPanel.add(champNom);
        formPanel.add(new JLabel("Prénom:"));
        formPanel.add(champPrenom);
        formPanel.add(new JLabel("Spécialité:"));
        formPanel.add(champSpecialite);
        formPanel.add(new JLabel("Téléphone:"));
        formPanel.add(champTelephone);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(champEmail);
        formPanel.add(new JLabel("Taux horaire (DA):"));
        formPanel.add(champTauxHoraire);
        
        // Boutons
        JPanel buttonPanel = new JPanel();
        final JButton btnValider = new JButton("Valider");
        final JButton btnAnnuler = new JButton("Annuler");
        
        btnValider.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Valider les données
                if (champMatricule.getText().trim().isEmpty() || 
                    champNom.getText().trim().isEmpty() || 
                    champPrenom.getText().trim().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(dialog, 
                        "Matricule, nom et prénom sont obligatoires.", 
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    // Créer l'avocat
                    Avocat nouvelAvocat = new Avocat(
                        champMatricule.getText().trim(),
                        champNom.getText().trim(),
                        champPrenom.getText().trim(),
                        champSpecialite.getText().trim()
                    );
                    
                    nouvelAvocat.setTelephone(champTelephone.getText().trim());
                    nouvelAvocat.setEmail(champEmail.getText().trim());
                    
                    // Taux horaire
                    double taux = 0.0;
                    try {
                        taux = Double.parseDouble(champTauxHoraire.getText().trim());
                    } catch (NumberFormatException ex) {
                        taux = 0.0;
                    }
                    nouvelAvocat.setTauxHoraire(taux);
                    
                    // Ajouter à la base
                    boolean succes = avocatDAO.ajouterAvocat(nouvelAvocat);
                    
                    if (succes) {
                        JOptionPane.showMessageDialog(dialog, 
                            "Avocat ajouté avec succès !", 
                            "Succès", 
                            JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        chargerAvocats(); // Rafraîchir la liste
                    } else {
                        JOptionPane.showMessageDialog(dialog, 
                            "Erreur lors de l'ajout de l'avocat.", 
                            "Erreur", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Erreur: " + ex.getMessage(), 
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        btnAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        buttonPanel.add(btnValider);
        buttonPanel.add(btnAnnuler);
        
        // Assembler la fenêtre
        dialog.setLayout(new BorderLayout());
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setVisible(true);
    }
    
    // Méthode simple pour supprimer un avocat
    private void supprimerAvocatSimple(int idAvocat) {
        try {
            // Méthode directe SQL (simple)
            boolean succes = executeDeleteAvocat(idAvocat);
            
            if (succes) {
                JOptionPane.showMessageDialog(this, 
                    "Avocat supprimé avec succès !", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                chargerAvocats();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Erreur lors de la suppression. L'avocat est peut-être lié à des dossiers.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Méthode utilitaire pour supprimer un avocat
    private boolean executeDeleteAvocat(int idAvocat) {
        try {
            java.sql.Connection conn = cabinetavocat10.dao.DatabaseConnection.getConnection();
            if (conn != null) {
                java.sql.PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Avocat WHERE idAvocat = ?");
                pstmt.setInt(1, idAvocat);
                int rows = pstmt.executeUpdate();
                pstmt.close();
                return rows > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}