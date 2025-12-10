package view;

import com.db4o.ObjectContainer;
import controller.cntSiswa;
import java.util.List;
import java.util.Scanner;
import model.Siswa;

/**
 *
 * @author rrian
 */
public class viewSiswa_cmd {
    ObjectContainer db;

    public viewSiswa_cmd(ObjectContainer db) {
        this.db = db;
    }
    public void input_data(){
        Scanner sc = new Scanner(System.in);
        Siswa sw = new Siswa();
        System.out.println("Input Data Siswa");
        System.out.print("Id : ");
        sw.setIdSiswa(sc.nextLine());
        System.out.print("Nama: ");
        sw.setNamaSiswa(sc.nextLine());
        System.out.print("Agama: ");
        sw.setAgama(sc.nextLine());
        System.out.print("Alamat: ");
        sw.setAlamat(sc.nextLine());
        System.out.print("Jurusan: ");
        sw.setJurusan(sc.nextLine());
        cntSiswa daoSiswa = new cntSiswa(db);
        daoSiswa.tambahSiswa(sw);
    }
    public void ubah_data(){
        Scanner sc = new Scanner(System.in);
        Siswa sw = new Siswa();
        System.out.println("Perubahan Data");
        System.out.print("Entri ID yang akan diubah: ");
        sw.setIdSiswa(sc.nextLine());
        cntSiswa daoSiswa = new cntSiswa(db);
        Siswa s = daoSiswa.cariSiswaByID(sw.getIdSiswa());
        if (s != null){
            System.out.println(s.toString());
            char ubah = ' ';
            System.out.print("ubah data? [y/t]: ");
            ubah = sc.next().charAt(0);
            if(ubah == 'y'){
                System.out.println("ID: "+ sw.getIdSiswa());
                sc = new Scanner(System.in);
                System.out.print("Nama: ");
                sw.setNamaSiswa(sc.nextLine());
                System.out.print("Alamat: ");
                sw.setAlamat(sc.nextLine());
                System.out.print("Agama: ");
                sw.setAgama(sc.nextLine());
                System.out.print("Jurusan: ");
                sw.setJurusan(sc.nextLine());
                daoSiswa.ubahSiswa(sw.getIdSiswa(), sw);
            }
        }
    }
    public void hapus_data(){
        Scanner sc = new Scanner(System.in);
        String id;
        System.out.println("Penghapusan Data");
        System.out.print("Entri ID yang akan dihapus");
        id = sc.nextLine();
        cntSiswa daoSiswa = new cntSiswa(db);
        Siswa s = daoSiswa.cariSiswaByID(id);
        if (s != null){
            System.out.println(s.toString());
            char hapus = ' ';
            System.out.print("yakin akan menghapus data? [y/t]");
            hapus = sc.next().charAt(0);
            if(hapus == 'y'){
                daoSiswa.hapusSiswa(id);
            }
        }
    }
    public void tampilkanData(){
        cntSiswa daoSiswa = new cntSiswa(db);
        List<Siswa> listSiswa = daoSiswa.GetAllSiswa();
        if(!listSiswa.isEmpty()){
            for (Siswa s : listSiswa){
                System.out.println(s.toString());
            }
        }
    }


}
