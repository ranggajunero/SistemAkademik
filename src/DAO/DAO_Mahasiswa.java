/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Koneksi.Database;
import java.util.List;
import Model.varMahasiswa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class DAO_Mahasiswa implements DAO_Interface<varMahasiswa>{
    
    Connection conn;
    public DAO_Mahasiswa(){
        conn =  Database.KoneksiDB();
    }
    
//    SQL
    String INSERT = "INSERT INTO mahasiswa(NIM, nama, alamat) VALUES(?,?,?)";
    String UPDATE = "UPDATE mahasiswa SET nama=?, alamat=? WHERE NIM=?";
    String DELETE = "DELETE FROM mahasiswa WHERE NIM=?";
    String SELECT_ALL = "SELECT * FROM mahasiswa";
    String SELECT_CARI = "SELECT * FROM mahasiswa WHERE NIM LIKE ?";
    String CARI = "SELECT * FROM mahasiswa WHERE NIM LIKE ?";    

    @Override
    public void insert(varMahasiswa object) {
        
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(CARI);
            st.setString(1, object.getvNIM());
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Data sudah pernah di simpan");
            } else {
                st = null;
                st = conn.prepareStatement(INSERT);
                st.setString(1, object.getvNIM());
                st.setString(2, object.getvNama());
                st.setString(3, object.getvAlamat());
                st.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil di simpan");
            }

            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public void update(varMahasiswa object) {
        PreparedStatement st = null;
        try {
            st = null;
            st = conn.prepareStatement(UPDATE);
            st.setString(1, object.getvNama());
            st.setString(2, object.getvAlamat());
            st.setString(3, object.getvNIM());
            st.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data Berhasil di ubah");

            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String nim) {
        PreparedStatement st = null;
        try {
            st = null;
            st = conn.prepareStatement(DELETE);
            st.setString(1, nim);
            st.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data Berhasil di hapus");

            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<varMahasiswa> getAll() {
        List<varMahasiswa> list = null;
        PreparedStatement st = null;

        try {
            st = null;
            list = new ArrayList<varMahasiswa>();
            st = conn.prepareStatement(SELECT_ALL);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                varMahasiswa objMhs = new varMahasiswa();
                objMhs.setvNIM(rs.getString("NIM"));
                objMhs.setvNama(rs.getString("Nama"));
                objMhs.setvAlamat(rs.getString("Alamat"));

                list.add(objMhs);
            }

            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<varMahasiswa> getCari(String key) {
        List<varMahasiswa> list = null;
        PreparedStatement st = null;

        try {
            st = null;
            list = new ArrayList<varMahasiswa>();
            st = conn.prepareStatement(SELECT_CARI);
            st.setString(1, "%" + key + "%");
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                varMahasiswa objMhs = new varMahasiswa();
                objMhs.setvNIM(rs.getString("NIM"));
                objMhs.setvNama(rs.getString("Nama"));
                objMhs.setvAlamat(rs.getString("Alamat"));

                list.add(objMhs);
            }

            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
            }
    
    
}
