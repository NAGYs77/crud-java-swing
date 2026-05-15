package com.skill.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.skill.config.DatabaseConnection;
import com.skill.model.Bullettin;

public class BullettinRepository {
    public void save (Bullettin moy){ 
        String sql ="INSERT INTO Bullettin (nom, prenom, parcours, années) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt =conn.prepareStatement(sql)){
            pstmt.setString(1, moy.getNom());
            pstmt.setString(2, moy.getPrenom());
            pstmt.setString(3, moy.getParcours());
            pstmt.setInt(4, moy.getAnnées());
          

            pstmt.executeUpdate();
            System.out.println("Bullettin enregister!");

              } catch (SQLException e) {
              e.printStackTrace();
        }
    }

}
