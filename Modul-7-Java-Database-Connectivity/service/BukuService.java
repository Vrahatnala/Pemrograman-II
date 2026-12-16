package service;

import dao.BukuDao;
import dao.impl.BukuDaoImpl;
import javafx.collections.ObservableList;
import model.Buku;

import java.sql.SQLException;

public class BukuService {
    private final BukuDao bukuDao = new BukuDaoImpl();

    public ObservableList<Buku> ambilSemua() throws SQLException {
        return bukuDao.ambilSemua();
    }

    public Buku cariById(int bukuId) throws SQLException {
        return bukuDao.cariById(bukuId);
    }

    public void tambah(Buku buku) throws SQLException {
        validasi(buku);
        bukuDao.tambah(buku);
    }

    public void ubah(Buku buku) throws SQLException {
        validasi(buku);
        bukuDao.ubah(buku);
    }

    public void hapus(int bukuId) throws SQLException {
        bukuDao.hapus(bukuId);
    }

    private void validasi(Buku buku) {
        if (buku.getJudul().isEmpty() || buku.getPenulis().isEmpty()) {
            throw new IllegalArgumentException("Judul dan penulis buku wajib diisi.");
        }
        if (buku.getHarga() < 0 || buku.getStok() < 0) {
            throw new IllegalArgumentException("Harga dan stok buku tidak boleh negatif.");
        }
    }
}