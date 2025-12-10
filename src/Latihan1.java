
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import model.Siswa;
import java.util.Scanner;
import view.viewSiswa_cmd;

public class Latihan1 {

    public static void main(String[] args) {
        final String DBFileName = "D:/Pemrograman/coba.Db4o";
        ObjectContainer db = Db4o.openFile(Db4o.newConfiguration(), DBFileName);
        view.viewSiswa_cmd vSiswa = new viewSiswa_cmd(db);
        Scanner sc = new Scanner(System.in);
        short jawab = 0;
        while (jawab != 5) {
            System.out.println("Menu : ");
            System.out.println("1. Input Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Ubah Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");
            jawab = sc.nextShort();
            switch (jawab) {
                case 1:
                    vSiswa.input_data();
                    break;
                case 2:
                    vSiswa.tampilkanData();
                    break;
                case 3:
                    vSiswa.ubah_data();
                    break;
                case 4:
                    vSiswa.hapus_data();
                    break;
                case 5:{
                    break;}
            }
        }db.close();
    }
}
