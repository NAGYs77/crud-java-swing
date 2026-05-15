package com.skill.view;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

public class UserView extends JFrame {
    private JPanel jPanel1;
    public JTextField txtName, txtFirstname, txtPassword; 
    public JButton btnLogin;
    private JLabel lblTitre, lblName, lblFirstname, lblPassword;

    public UserView() {
        initComponents();
        setTitle("Système de Gestion de Scolaire");
        setSize(750, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        jPanel1.setBackground(new Color(51, 255, 153));

        lblTitre = new JLabel("Bienvenue cher Enseignant");
        lblTitre.setFont(new Font("Trebuchet MS", Font.BOLD, 20));
        lblTitre.setBounds(60, 20, 300, 30);
        jPanel1.add(lblTitre);

        // Nom
        lblName = new JLabel("Nom :");
        lblName.setBounds(40, 80, 100, 25);
        jPanel1.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(150, 80, 200, 25);
        jPanel1.add(txtName);

        // Prénom
        lblFirstname = new JLabel("Prénom :");
        lblFirstname.setBounds(40, 120, 100, 25);
        jPanel1.add(lblFirstname);
        txtFirstname = new JTextField();
        txtFirstname.setBounds(150, 120, 200, 25);
        jPanel1.add(txtFirstname);

        // Password
        lblPassword = new JLabel("Mot de passe :");
        lblPassword.setBounds(40, 160, 100, 25);
        jPanel1.add(lblPassword);
        txtPassword = new JPasswordField(); 
        txtPassword.setBounds(150, 160, 200, 25);
        jPanel1.add(txtPassword);

        // Bouton
        btnLogin = new JButton("Connexion");
        btnLogin.setBounds(150, 220, 120, 35);
        jPanel1.add(btnLogin);

        this.add(jPanel1);
    }
}