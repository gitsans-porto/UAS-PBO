package interf;

import java.util.List;
import model.Kelas;

public interface intKelas {
    public void tambahKelas(Kelas k);
    public void ubahKelas(String id, Kelas baru);
    public void hapusKelas(String id);
    public Kelas cariKelas(String id);
    public List<Kelas> cariKelasByJurusan(String jurusan);
    public List<Kelas> cariKelasByNama(String nama);
}
