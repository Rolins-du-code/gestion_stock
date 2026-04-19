package gestion_stocks;
import java.awt.*;
import java.sql.Connection;
import java.time.LocalDate;
import java.sql.*;
import javax.swing.*;
public class FormulaireCommande extends JFrame {
        JTextField textIdClient, textAdresse , textQt, textCode;
        JButton btnSave;

        public FormulaireCommande () {
            setTitle("Nouvelle Commande");
            setSize(400, 250);
            setLayout(new GridLayout(5, 2, 5, 5));
            add(new JLabel("ID client"));
            add(textIdClient = new JTextField());
            add( new JLabel( "Addresse du client"));
            add(textAdresse = new JTextField());
            add(new JLabel("Quantite"));
            add(textQt = new JTextField());
            add(new JLabel("Code Produit"));
            add(textCode =  new JTextField());
            add(btnSave = new JButton("Enregistrer"));
            
            btnSave.addActionListener(e -> enregister());
            setVisible(true);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
        }

        void enregister() {
            try {
                Connection conn = DBConnection.getConnection();
                String sql1 = "INSERT INTO  commande (dateCommande, idClient, addressLivraison) VALUES (?, ?, ?)";
                String sql2 = "INSERT INTO ligne_commande VALUES (?, ?, ?)";
                var ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
                ps1.setString(1, LocalDate.now().toString());
                ps1.setInt(2, Integer.parseInt(textIdClient.getText()));
                ps1.setString(3, textAdresse.getText());
                ps1.executeUpdate();
                // recuperation de la clee pour pouvoir inserez dans la table ligne_commande
                ResultSet rs = ps1.getGeneratedKeys();
                rs.next();
                int id = rs.getInt(1);
                // ont insert maintenant dans ligne commande
                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1, id);
                ps2.setString(2, textCode.getText());
                ps2.setInt(3, Integer.parseInt((textQt.getText())));
                ps2.executeUpdate();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,  "Erreur" + e.getMessage());
            }
        }

         public static void main (String[] args) {
        new FormulaireCommande();
    }
}
