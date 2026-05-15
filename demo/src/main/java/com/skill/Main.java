package com.skill;

import javax.swing.SwingUtilities;
import com.skill.model.User;
import com.skill.view.UserView;
import com.skill.controller.UserController;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            User model = new User();
            UserView view = new UserView();
            new UserController(model, view);
            view.setVisible(true);
        });
    }
}