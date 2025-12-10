/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Saif Ali Teyao
 */
public class Mapel {
    private String idMapel;
    private String namaMapel;
    private String kategori;
    private String keterangan;

    public Mapel() {
    }

    public Mapel(String idMapel, String namaMapel, String kategori, String keterangan) {
        this.idMapel = idMapel;
        this.namaMapel = namaMapel;
        this.kategori = kategori;
        this.keterangan = keterangan;
    }

    public String getIdMapel() {
        return idMapel;
    }

    public String getNamaMapel() {
        return namaMapel;
    }

    public String getKategori() {
        return kategori;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setIdMapel(String idMapel) {
        this.idMapel = idMapel;
    }

    public void setNamaMapel(String namaMapel) {
        this.namaMapel = namaMapel;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
    
     
}
