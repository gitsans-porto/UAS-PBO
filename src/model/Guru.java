package model;

public class Guru {
    private String idGuru;
    private String namaGuru;
    private String jenkel;
    private String agama;
    private String alamat;
    private String mapel;

    public Guru() {
    }

    
    public Guru(String idGuru, String namaGuru, String jenkel, String agama, String alamat, String mapel) {
        this.idGuru = idGuru;
        this.namaGuru = namaGuru;
        this.jenkel = jenkel;
        this.agama = agama;
        this.alamat = alamat;
        this.mapel = mapel;
    }

    public String getIdGuru() {
        return idGuru;
    }

    public String getNamaGuru() {
        return namaGuru;
    }

    public String getJenkel() {
        return jenkel;
    }

    public String getAgama() {
        return agama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getMapel() {
        return mapel;
    }

    public void setIdGuru(String idGuru) {
        this.idGuru = idGuru;
    }

    public void setNamaGuru(String namaGuru) {
        this.namaGuru = namaGuru;
    }

    public void setJenkel(String jenkel) {
        this.jenkel = jenkel;
    }

    public void setAgama(String agama) {
        this.agama = agama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setMapel(String mapel) {
        this.mapel = mapel;
    }
    
}
