/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Saif Ali Teyao
 */
public class Kelas {
    private String idKelas;
    private String namaKelas;
    private String jurusan;
    private String waliKelas;

    public Kelas() {
    }

    public Kelas(String idKelas, String namaKelas, String jurusan, String waliKelas) {
        this.idKelas = idKelas;
        this.namaKelas = namaKelas;
        this.jurusan = jurusan;
        this.waliKelas = waliKelas;
    }

    public String getIdKelas() {
        return idKelas;
    }

    public String getNamaKelas() {
        return namaKelas;
    }

    public String getJurusan() {
        return jurusan;
    }

    public String getWaliKelas() {
        return waliKelas;
    }

    public void setIdKelas(String idKelas) {
        this.idKelas = idKelas;
    }

    public void setNamaKelas(String namaKelas) {
        this.namaKelas = namaKelas;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public void setWaliKelas(String waliKelas) {
        this.waliKelas = waliKelas;
    }
    
    
}
