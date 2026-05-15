package com.skill.controller;

import com.skill.model.User;
import com.skill.view.HomeView;
import com.skill.view.UserView;

public class UserController {
    private User model;
    private UserView view;

    public UserController(User model, UserView view) {
        this.model = model;
        this.view = view;    

        this.view.btnLogin.addActionListener(e -> {
            String nom = view.txtName.getText();
            String prenom = view.txtFirstname.getText();
            String password = view.txtPassword.getText(); 

        
            this.model.setNom(nom);
            this.model.setPrenom(prenom);
            this.model.setPassword(password);

            System.out.println("Tentative de connexion pour : " + this.model.getNom());

       
            HomeView home = new HomeView(this.model.getNom());
            
         
            new HomeController(home);
            home.setVisible(true);
            this.view.dispose();
        });
    }
}