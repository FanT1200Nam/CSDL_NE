package com.bookingcinema.model;

public class TheLoai {
    private int idTheLoai;
    private String noiDung;

    public TheLoai() {}

    public TheLoai(int idTheLoai, String noiDung) {
        this.idTheLoai = idTheLoai;
        this.noiDung = noiDung;
    }

    public int getIdTheLoai() { return idTheLoai; }
    public void setIdTheLoai(int idTheLoai) { this.idTheLoai = idTheLoai; }

    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }
}