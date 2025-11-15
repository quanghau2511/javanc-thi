/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List; 
import model.TheLoai;
/**
 *
 * @author ADMIN
 */
public class SanPhamDao {
     Connection conn;
    PreparedStatement ps;
    ResultSet rs;
    
    public List<TheLoai> getAllTheLoai() {
        List<TheLoai> listTL = new ArrayList<>();
        String sql = "SELECT MaTL, TenLoai FROM TheLoai";
        try {
            // Lưu ý: Đề bài dùng DbContext().getConnection(), bạn nên đảm bảo
            // lớp context của bạn là DBContext hoặc DbContext.
            conn = new DBContext().getConnection(); 
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String maTL = rs.getString("MaTL");
                String tenLoai = rs.getString("TenLoai");
                listTL.add(new TheLoai(maTL, tenLoai));
            }
        } catch (SQLException ex) {
            System.out.println("Loi getAllTheLoai: " + ex.toString());
        } finally {
            closeResources();
        }
        return listTL;
    }
  
    public TheLoai getTheLoaiByMaTL(String maTL) {
        String sql = "SELECT MaTL, TenLoai FROM TheLoai WHERE MaTL = ?";
        try {
            conn = new DBContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, maTL); // Set tham số cho dấu ?
            rs = ps.executeQuery();
            
            if (rs.next()) {
                return new TheLoai(rs.getString("MaTL"), rs.getString("TenLoai"));
            }
        } catch (SQLException ex) {
            System.out.println("Loi getTheLoaiByMaTL: " + ex.toString());
        } finally {
            closeResources();
        }
        return null;
    }
    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
        }
    }

    private static class DBContext {

        public DBContext() {
        }

        private Connection getConnection() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}
            
