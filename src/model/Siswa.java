package model;

public class Siswa {

    private String idSiswa;
    private String namaSiswa;
    private String agama;
    private String alamat;
    private String jurusan;

    public Siswa() {
    }

    public String getIdSiswa() {
        return idSiswa;
    }

    public void setIdSiswa(String idSiswa) {
        this.idSiswa = idSiswa;
    }

    public String getNamaSiswa() {
        return namaSiswa;
    }

    public void setNamaSiswa(String namaSiswa) {
        this.namaSiswa = namaSiswa;
    }

    public String getAgama() {
        return agama;
    }

    public void setAgama(String agama) {
        this.agama = agama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Siswa{");
        sb.append("idSiswa=").append(idSiswa);
        sb.append(", namaSiswa=").append(namaSiswa);
        sb.append(", agama=").append(agama);
        sb.append(", alamat=").append(alamat);
        sb.append(", jurusan=").append(jurusan);
        sb.append('}');
        return sb.toString();
    }
}
