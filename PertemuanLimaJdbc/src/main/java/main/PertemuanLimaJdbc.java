/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import model.Database;
import model.Siswa;


/**
 *
 * @author User
 */
public class PertemuanLimaJdbc {

    public static void main(String[] args) {
        Database db = new Database();
        Connection conn = db.openConnection();
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM siswa");
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String kelas = rs.getString("kelas");
                
                Siswa siswa1 = new Siswa(id, nama, kelas);
                System.out.println("NIS: " + siswa1.getId() + " | Nama: " + siswa1.getNama() + " | Kelas: " + siswa1.getKelas());
            } 
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        
    }
}
