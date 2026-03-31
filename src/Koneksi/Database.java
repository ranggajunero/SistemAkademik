/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Koneksi;

import java.util.Properties;
import java.sql.Connection;
import java.io.FileInputStream;
import javax.swing.JOptionPane;
import java.sql.DriverManager;

public class Database {
    static Properties mygame;
    static String driver, database, user, pass;
    static Connection conn;

    public static Connection KoneksiDB() {
        if (conn == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/db_akademik";
                String user = "root";
                String pass = "";

                Class.forName("com.mysql.jdbc.Driver");
                conn = DriverManager.getConnection(url, user, pass);

                JOptionPane.showMessageDialog(null, "Koneksi berhasil");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Koneksi gagal");
                ex.printStackTrace();
            }
        }
        return conn;
    }
}