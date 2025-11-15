/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import model.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ADMIN
 */
public class TheLoaiDao {
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;
    private SanPham mapResultSetToSanPham(ResultSet rs) throws Exception {
        SanPham sp = new SanPham();
        sp.setMaSP(rs.getString("MaSP"));
        sp.setTenSP(rs.getString("TenSP"));
        sp.setDonGia(rs.getBigDecimal("DonGia")); // Lấy giá trị BigDecimal
        sp.setSoLuong(rs.getInt("SoLuong"));
        sp.setMaTL(rs.getString("MaTL"));
        sp.setHinhAnh(rs.getString("HinhAnh"));
        sp.setNoiCapNhat(rs.getString("NoiCapNhat"));
        sp.setChuyenMuc(rs.getString("ChuyenMuc"));
        return sp;
    
}
    public List<SanPham> getAllSanPham() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham ORDER BY DonGia ASC"; // Yêu cầu đề bài
        
        try {
            conn = new DBContext().getConnection(); 
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(mapResultSetToSanPham(rs));
            }
        } catch (Exception ex) {
            System.out.println("Loi getAllSanPham: " + ex.toString());
        } finally {
            closeResources();
        }
        return list;
    }
    public List<SanPham> getSanPhamByMaTL(String maTL) {
        List<SanPham> list = new ArrayList<>();
        // Truy vấn có điều kiện WHERE và sắp xếp ORDER BY
        String sql = "SELECT * FROM SanPham WHERE MaTL = ? ORDER BY DonGia ASC";
        
        try {
            conn = new DBContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, maTL);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                list.add(mapResultSetToSanPham(rs));
            }
        } catch (Exception ex) {
            System.out.println("Loi getSanPhamByMaTL: " + ex.toString());
        } finally {
            closeResources();
        }
        return list;
    }

    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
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
