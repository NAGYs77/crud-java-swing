package com.skill.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.PrinterException;

public class BullettinViewPanel1 extends JPanel {
    private JPanel pnlRows;
    private JPanel mainContent;
    private JTable table;

    public BullettinViewPanel1() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(Color.WHITE);

        JLabel lblHeader = new JLabel("Gestion de bullettin", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        add(lblHeader, BorderLayout.NORTH);

        mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(Color.WHITE);

        pnlRows = new JPanel();
        pnlRows.setLayout(new BoxLayout(pnlRows, BoxLayout.Y_AXIS));
        pnlRows.setBackground(Color.WHITE);
        pnlRows.add(createCrudRow());

        mainContent.add(pnlRows);
        mainContent.add(Box.createVerticalStrut(20));
        mainContent.add(createStaticTablePanel());

        JScrollPane mainScroll = new JScrollPane(mainContent);
        mainScroll.setBorder(null);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        add(mainScroll, BorderLayout.CENTER);
    }

  
    private JPanel createCrudRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        JTextField txtNom = new JTextField(10);
        JTextField txtPrenom = new JTextField(10);
        JTextField txtParcours = new JTextField( 5);
        JTextField txtAnnées = new JTextField( 10);

        JButton btnValide = new JButton("Valider");
        btnValide.setBackground(new Color(40, 167, 69));
        btnValide.setForeground(Color.WHITE);

        btnValide.addActionListener(e->{
            if(!txtNom.getText().isEmpty() && !txtPrenom.getText().isEmpty() && !txtParcours.getText().isEmpty() && !txtAnnées.getText().isEmpty()) {
                pnlRows.add(createDataRow(txtNom.getText(), txtPrenom.getText(), txtParcours.getText(), txtAnnées.getText()));
                txtNom.setText(""); txtPrenom.setText(""); txtParcours.setText("");  txtAnnées.setText(""); 
                mainContent.revalidate();
                mainContent.repaint();
            }
        });

        row.add(new JLabel("Nom:")); row.add(txtNom);
        row.add(new JLabel("Prénom:")); row.add(txtPrenom);
        row.add(new JLabel("Parcours:")); row.add(txtParcours);
        row.add(new JLabel("Années:")); row.add(txtAnnées);
        row.add(btnValide);
        return row;
    }

    private JPanel createDataRow(String nom, String prenom, String parcours, String années) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        JLabel lblNom = new JLabel(nom);
        JLabel lblPrenom = new JLabel(prenom);
        JLabel lblParcours = new JLabel(parcours);
        JLabel lblAnnées = new JLabel(années);

        JButton btnModif = new JButton("✎");
        JButton btnDelete = new JButton("\uD83D\uDDD1");
        btnDelete.setForeground(Color.RED);

        btnDelete.addActionListener(e->{
            pnlRows.remove(row);
            mainContent.revalidate();
            mainContent.repaint();
        });

        btnModif.addActionListener(e -> {
            JTextField fieldNom = new JTextField(lblNom.getText());
            JTextField fieldPrenom = new JTextField(lblPrenom.getText());
            JTextField fieldParcours = new JTextField(lblParcours.getText());
            JTextField fieldAnnées = new JTextField(lblAnnées.getText());
            Object[] message = { "Nom:", fieldNom, "Prénom:", fieldPrenom, "Parcours:", fieldParcours, "Années:", fieldAnnées };
            int option = JOptionPane.showConfirmDialog(null, message, "Modifier", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                lblNom.setText(fieldNom.getText()); lblPrenom.setText(fieldPrenom.getText());
                lblParcours.setText(fieldParcours.getText()); lblAnnées.setText(fieldAnnées.getText());
            }
        });

        row.add(new JLabel("Nom:")); row.add(lblNom);
        row.add(new JLabel("Prénom:")); row.add(lblPrenom);
        row.add(new JLabel("Parcours:")); row.add(lblParcours);
        row.add(new JLabel("Années:")); row.add(lblAnnées);
        row.add(btnModif); row.add(btnDelete);
        return row;
    }

    
    private JPanel createStaticTablePanel() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.WHITE);

        JPanel wrapperTable = new JPanel(new GridBagLayout());
        wrapperTable.setBackground(Color.WHITE);

        String[] columnNames = {"Matière", "Coefficient", "Note / 20"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 10);
        table = new JTable(model);
        
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(450, 200));
        wrapperTable.add(tableScroll);

       
        JButton btnPrint = new JButton("Imprimer le Bulletin");
        btnPrint.setBackground(new Color(40, 167, 69)); 
        btnPrint.setForeground(Color.WHITE);
        btnPrint.setFont(new Font("Arial", Font.BOLD, 14));
        btnPrint.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnPrint.addActionListener(e -> {
            try {
                
                boolean complete = table.print(JTable.PrintMode.FIT_WIDTH, 
                    new java.text.MessageFormat("Bulletin de Notes"), 
                    new java.text.MessageFormat("Page {0}"));
                
                if (complete) {
                    JOptionPane.showMessageDialog(this, "Impression terminée");
                }
            } catch (PrinterException pe) {
                JOptionPane.showMessageDialog(this, "Erreur d'impression : " + pe.getMessage());
            }
        });

        container.add(wrapperTable);
        container.add(Box.createVerticalStrut(15)); 
        container.add(btnPrint);
        container.add(Box.createVerticalStrut(20));

        return container;
    }
}