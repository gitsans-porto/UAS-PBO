package controller;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import interf.intSiswa;
import java.util.ArrayList;
import java.util.List;
import model.Siswa;

public class cntSiswa implements intSiswa{
    
    ObjectContainer db;

    public cntSiswa(ObjectContainer db) {
        this.db = db;
    }
    
    @Override
    public void tambahSiswa(Siswa s) {
        db.store(s);
    }

    @Override
    public void ubahSiswa(String id, Siswa s) {
        if (cariSiswaByID(id) != null) {
            Query qr = db.query();
            qr.constrain(Siswa.class);
            qr.descend("idSiswa").constrain(id);
            ObjectSet result = qr.execute();
            if(result.hasNext()){
                Siswa found = (Siswa) result.next();
                found.setNamaSiswa(s.getNamaSiswa());
                found.setAlamat(s.getAlamat());
                found.setJurusan(s.getJurusan());
                found.setAgama(s.getAgama());
                db.store(found);
            }
        }
    }

    @Override
    public void hapusSiswa(String id) {
        if (cariSiswaByID(id) != null) {
            Query qr = db.query();
            qr.constrain(Siswa.class);
            qr.descend("idSiswa").constrain(id);
            ObjectSet result = qr.execute();
            if(result.hasNext()){
                db.delete(result.next());
            }
        }
    }

    @Override
    public List<Siswa> cariSiswaByJurusan(String jurusan) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ArrayList<Siswa> cariSiswaByNama(String nama) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Siswa cariSiswaByID(String id) {
        Siswa s = null;
        Query qr = db.query();
        qr.constrain(Siswa.class);
        qr.descend("idSiswa").constrain(id);
        ObjectSet result = qr.execute();
        if(result.hasNext()){
            s = (Siswa) result.next();
        }
        return s;
    }
    public List<Siswa> GetAllSiswa (){
        List<Siswa> listSiswa = null;
        ObjectSet result = db.queryByExample(new Siswa());
        if (result.hasNext()){
            listSiswa = new ArrayList<>();
            while (result.hasNext()){
                Siswa sw = (Siswa) result.next();
                listSiswa.add(sw);
            }
        }return listSiswa;
}

}   