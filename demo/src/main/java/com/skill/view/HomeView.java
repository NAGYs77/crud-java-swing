package com.skill.view;

import javax.swing.*;
import java.awt.*;

public class HomeView extends JFrame {
 
    public JButton btnGestionProffesseur = new JButton("Gestion Enseignants");
    public JButton btnGestionEtudiant = new JButton("Gestion Étudiants");
    public JButton btnGestionDesNote = new JButton("Notes & Matières");
    public JButton btnGestionDesBullettin = new JButton("Bullettin des Etudiant(e)s");


    public CardLayout cardLayout = new CardLayout();
    public JPanel pnlMainContent = new JPanel(cardLayout);

    public HomeView(String username) {
        setTitle("Tableau de bord - Bienvenue " + username);
        setSize(1500, 1000); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

      
        JLabel lblTitre = new JLabel("Système de Gestion Scolaire", SwingConstants.CENTER);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitre.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitre, BorderLayout.NORTH);

       
        JPanel pnlMenu = new JPanel();
        pnlMenu.setLayout(new BoxLayout(pnlMenu, BoxLayout.Y_AXIS));
        pnlMenu.setBackground(new Color(240, 240, 240));
        pnlMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Dimension btnSize = new Dimension(220, 50);
        btnGestionProffesseur.setMaximumSize(btnSize);
        btnGestionEtudiant.setMaximumSize(btnSize);
        btnGestionDesNote.setMaximumSize(btnSize);
        btnGestionDesBullettin.setMaximumSize(btnSize);

        pnlMenu.add(btnGestionProffesseur);
        pnlMenu.add(Box.createRigidArea(new Dimension(0, 15))); 
        pnlMenu.add(btnGestionEtudiant);
        pnlMenu.add(Box.createRigidArea(new Dimension(0, 15)));
        pnlMenu.add(btnGestionDesNote);
        pnlMenu.add(Box.createRigidArea(new Dimension(0, 15)));
        pnlMenu.add(btnGestionDesBullettin);
        pnlMenu.add(Box.createRigidArea(new Dimension(0, 15)));

        add(pnlMenu, BorderLayout.WEST);

        JPanel viewHome = new JPanel();
        viewHome.add(new JLabel("Bienvenue ! Sélectionnez une option à gauche."));
        
     
        pnlMainContent.add(viewHome, "HOME");
        pnlMainContent.add(new ProfViewPanel1(), "PROF");
        pnlMainContent.add(new StudentViewPanel1(), "STUDENT");
        pnlMainContent.add(new GradeViewPanel1(), "NOTE");
        pnlMainContent.add(new BullettinViewPanel1(), "BULLETTIN");
        add(pnlMainContent, BorderLayout.CENTER);
    }
}