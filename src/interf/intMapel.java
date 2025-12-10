/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interf;

import java.util.List;
import model.Mapel;

/**
 *
 * @author Saif Ali Teyao
 */
public interface intMapel {
    public void tambahMapel(Mapel m);
    public void ubahMapel(String id, Mapel baru);
    public void hapusMapel(String id);
    public Mapel cariMapel(String id);
    public List<Mapel> cariMapelByNama(String nama);
    public List<Mapel> cariMapelByKategori(String kategori);
}
