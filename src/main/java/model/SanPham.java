/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.math.BigDecimal;

/**
 *
 * @author ADMIN
 */
public class SanPham {

    
    private String maSP;
    private String tenSP;
    private BigDecimal donGia;
    private int soLuong;
    private String maTL; 
    private String hinhAnh;
    private String noiCapNhat;
    private String chuyenMuc;

    public SanPham() {
    }

    
    public SanPham(String maSP, String tenSP, BigDecimal donGia, int soLuong, String maTL, String hinhAnh, String noiCapNhat, String chuyenMuc) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.maTL = maTL;
        this.hinhAnh = hinhAnh;
        this.noiCapNhat = noiCapNhat;
        this.chuyenMuc = chuyenMuc;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }
    
    public String getTenSP() {
        return tenSP;
    }
    
    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
    public String getMaTL() {
        return maTL;
    }

    public void setMaTL(String maTL) {
        this.maTL = maTL;
    }
    
    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    @Override
    public String toString() {
        return "SanPham{" +
                "maSP='" + maSP + '\'' +
                ", tenSP='" + tenSP + '\'' +
                ", donGia=" + donGia +
                ", soLuong=" + soLuong +
                ", maTL='" + maTL + '\'' +
                ", hinhAnh='" + hinhAnh + '\'' +
                ", noiCapNhat='" + noiCapNhat + '\'' +
                ", chuyenMuc='" + chuyenMuc + '\'' +
                '}';
    }

    public void setNoiCapNhat(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setChuyenMuc(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}