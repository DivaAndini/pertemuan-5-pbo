/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author User
 */
public class Database {
    private Connection conn;
    private final static String URL = "jdbc:mysql://localhost:3306/sekolah_java";
    private final static String USER = "root";
    private final static String PASSWORD = "";

    public Connection openConnection() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi ke database berhasil!");
        } catch (SQLException e) {
            System.out.println("Koneksi ke database gagal: " + e.getMessage());
        }
        return conn;
    }
    
    public void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Koneksi ke database ditutup!");
            }
        } catch (SQLException e) {
            System.out.println("Koneksi ke database gagal ditutup: " + e.getMessage());
        }
    }
}
