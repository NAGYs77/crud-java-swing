package com.skill.controller;

import com.skill.view.HomeView;

public class HomeController {
    private HomeView view;

    public HomeController(HomeView view) {
        this.view = view;
        initController();
    }

    private void initController() {
        this.view.btnGestionProffesseur.addActionListener(e -> {
            view.cardLayout.show(view.pnlMainContent, "PROF");
            
        });

        this.view.btnGestionEtudiant.addActionListener(e -> {
            view.cardLayout.show(view.pnlMainContent, "STUDENT");
        });

        this.view.btnGestionDesNote.addActionListener(e -> {
            view.cardLayout.show(view.pnlMainContent, "NOTE");
        });

         this.view.btnGestionDesBullettin.addActionListener(e -> {
            view.cardLayout.show(view.pnlMainContent, "BULLETTIN");
        });
    }
}