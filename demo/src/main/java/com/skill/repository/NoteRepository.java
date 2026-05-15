package com.skill.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.skill.config.DatabaseConnection;
import com.skill.model.Note;

public class NoteRepository {
    public void save (Note note){
        String sql ="INSERT INTO Note (nom, prenom, matiere, note) VALUES(?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, note.getNom());
            pstmt.setString(2, note.getPrenom());
            pstmt.setString(3, note.getMatiere());
            pstmt.setInt(4, note.getNote());

            pstmt.executeUpdate();
            System.out.println("Note bien Enregistré!");

             } catch (SQLException e) {
            e.printStackTrace();


        }
    }

}
