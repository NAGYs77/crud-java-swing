package com.skill.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.skill.config.DatabaseConnection;
import com.skill.model.Etudiant;

public class EtudiantRepository {
    public void save (Etudiant stud){
        String sql = "INSERT INTO Etudiant (nom, prenom, classe) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
                pstmt.setString(1, stud.getNom());
                pstmt.setString(2, stud.getPrenom());
                pstmt.setString(3, stud.getClasse());

                   pstmt.executeUpdate();
                   System.out.println("Etudiant bien Enrégisté!");

                     } catch (SQLException e) {
                      e.printStackTrace();

            }
        
    }

}
