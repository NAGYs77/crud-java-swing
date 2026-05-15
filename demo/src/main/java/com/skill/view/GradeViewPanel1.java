
package com.skill.view;

import javax.swing.*;
import java.awt.*;

public class GradeViewPanel1 extends JPanel {

    private JPanel pnlRows;

    public GradeViewPanel1() {
        setLayout(new BorderLayout());

        
   
        JLabel lblHeader = new JLabel("Gestion de Notes", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblHeader, BorderLayout.NORTH);

        // Container for rows
        pnlRows = new JPanel();
        pnlRows.setLayout(new BoxLayout(pnlRows, BoxLayout.Y_AXIS));

        
        pnlRows.add(createCrudRow());
        
        add(new JScrollPane(pnlRows), BorderLayout.CENTER);
    }

    private JPanel createCrudRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

    
        JTextField txtNom = new JTextField(10);
        JTextField txtPrenom = new JTextField(10);
        JTextField txtNote = new JTextField( 5);
        JTextField txtMatiere = new JTextField( 10);

        JButton btnValide = new JButton("Valider");
        btnValide.setBackground(new Color(40, 167, 69)); // Success Green
        btnValide.setForeground(Color.WHITE);

        btnValide.addActionListener(e->{
            if(!txtNom.getText().isEmpty() && !txtNote.getText().isEmpty()) {
                pnlRows.add(createDataRow(txtNom.getText(), txtPrenom.getText(), txtMatiere.getText(), txtNote.getText()));
                txtNom.setText(""); txtPrenom.setText(""); txtMatiere.setText("");  txtNote.setText("");

                pnlRows.revalidate();
                pnlRows.repaint();
            }
            
        }

        );
    

      
        row.add(new JLabel("Nom:"));
        row.add(txtNom);
        row.add(new JLabel("Prénom:"));
        row.add(txtPrenom);
        row.add(new JLabel("Matiere:"));
        row.add(txtMatiere);
        row.add(new JLabel("Note:"));
        row.add(txtNote);
        row.add(btnValide);
      

        return row;
    }



   private JPanel createDataRow(String nom, String prenom, String matiere, String note) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        JLabel lblNom = new JLabel(nom);
        JLabel lblPrenom = new JLabel(prenom);
        JLabel lblMatiere = new JLabel(matiere);
        JLabel lblNote = new JLabel(note);

        JButton btnSave = new JButton("Enregistré");
        btnSave.setForeground(Color.WHITE);
        btnSave.setBackground(new Color(40, 167, 69));

        JButton btnModif = new JButton("✎");
        
        JButton btnDelete = new JButton("\uD83D\uDDD1");
        btnDelete.setForeground(Color.RED);

        btnDelete.addActionListener(e -> {
            pnlRows.remove(row);
            pnlRows.revalidate();
            pnlRows.repaint();
        });

        

      btnModif.addActionListener(e -> {
    // On récupère le texte actuel affiché dans les labels
    JTextField fieldNom = new JTextField(lblNom.getText());
    JTextField fieldPrenom = new JTextField(lblPrenom.getText());
    JTextField fieldMatiere = new JTextField(lblMatiere.getText());
    JTextField fieldNote = new JTextField(lblNote.getText().replace("/20", "")); // On enlève le /20 pour l'édition

    Object[] message = {
        "Nom:", fieldNom,
        "Prénom:", fieldPrenom,
        "Matière:", fieldMatiere,
        "Note:", fieldNote
    };

    int option = JOptionPane.showConfirmDialog(null, message, "Modifier l'étudiant", JOptionPane.OK_CANCEL_OPTION);
    
    if (option == JOptionPane.OK_OPTION) {
        lblNom.setText(fieldNom.getText());
        lblPrenom.setText(fieldPrenom.getText());
        lblMatiere.setText(fieldMatiere.getText());
        lblNote.setText(fieldNote.getText());

      
      
    }
});

        row.add(new JLabel("Nom:")); row.add(lblNom);
        row.add(new JLabel("Prénom:")); row.add(lblPrenom);
        row.add(new JLabel("Matiere:")); row.add(lblMatiere);
        row.add(new JLabel("Note:")); row.add(lblNote);
        row.add(btnModif);
        row.add(btnDelete);

        return row;
    }
}