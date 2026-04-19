package gestion_stocks;

import java.awt.*;
import java.sql.Connection;

import javax.swing.*;
public class FormulaireClient extends JFrame {

    JTextField textNom, textPrenom, textTel;
    JButton  btnEnregistrer;
    public FormulaireClient() {
        setTitle("Formulaire Client");
        setSize(500, 350);
        setTitle("Nouveau Client");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        //le grid layout pour organiser les composants en 4 lignes et 2 colonnes
        setLayout(new GridLayout(4, 2, 5, 5));
        // Création des composants Ajout des aonne de saisie
        add(new JLabel("Nom client:"));
        add(textNom = new JTextField());
        add( new JLabel("Prénom client:"));
        add(textPrenom = new JTextField());
        add(new JLabel("Téléphone client:"));
        add( textTel = new JTextField());
        add(btnEnregistrer = new JButton("Enregistrer"));

        btnEnregistrer.addActionListener(e -> enregister());
    }

    public void enregister() {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO clients (nom, prenom, telephone) VALUES (?, ?, ?)";
            var ps = conn.prepareStatement(sql);
            ps.setString(1, textNom.getText());
            ps.setString(2, textPrenom.getText());
            ps.setString(3, textTel.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Client enregistré avec succès!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur" + e.getMessage());
            e.printStackTrace();
        }
    }
    public static void main (String[] args) {
        new FormulaireClient();
    }
}
