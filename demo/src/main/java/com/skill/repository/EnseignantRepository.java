package com.skill.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.skill.config.DatabaseConnection;
import com.skill.model.Enseignant;

public class EnseignantRepository {
    public void save (Enseignant prof){
        String sql = "INSERT INTO Enseignant (nom, prenom, matiere) VALUE (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, prof.getNom());
            pstmt.setString(2, prof.getPrenom());
            pstmt.setString(3, prof.getMatiere());

            pstmt.executeUpdate();
            System.out.println("Enseignant enregister!");

            } catch (SQLException e) {
            e.printStackTrace();
            

        }
    }
   

}
