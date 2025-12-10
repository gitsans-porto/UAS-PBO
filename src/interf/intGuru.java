package interf;

import java.util.List;
import model.Guru;

public interface intGuru {
 public void tambahGuru(Guru g);
 public void ubahGuru(String id, Guru baru);
 public void hapusGuru(String id);
 public Guru cariGuru(String id);
 public List<Guru> cariGuruByMapel(String mapel);
 public List<Guru> cariGuruByNama(String nama);
    
}
