package service;

import dao.BukuDao;
import dao.PenjualanDao;
import dao.impl.BukuDaoImpl;
import dao.impl.PenjualanDaoImpl;
import javafx.collections.ObservableList;
import model.Buku;
import model.Penjualan;

import java.sql.SQLException;

public class PenjualanService {
    private final PenjualanDao penjualanDao = new PenjualanDaoImpl();
    private final BukuDao bukuDao = new BukuDaoImpl();

    public ObservableList<Penjualan> ambilSemua() throws SQLException {
        return penjualanDao.ambilSemua();
    }

    public void tambah(Penjualan penjualan, boolean hitungOtomatis) throws SQLException {
        if (penjualan.getJumlah() <= 0) {
            throw new IllegalArgumentException("Jumlah penjualan harus lebih dari 0.");
        }
        if (hitungOtomatis) {
            Buku buku = bukuDao.cariById(penjualan.getBukuId());
            if (buku == null) {
                throw new IllegalArgumentException("Buku dengan ID tersebut tidak ditemukan.");
            }
            penjualan.setTotalHarga((long) buku.getHarga() * penjualan.getJumlah());
        } else if (penjualan.getTotalHarga() < 0) {
            throw new IllegalArgumentException("Total harga tidak boleh negatif.");
        }
        penjualanDao.tambah(penjualan);
    }

    public void ubah(Penjualan penjualan) throws SQLException {
        if (penjualan.getJumlah() <= 0 || penjualan.getTotalHarga() < 0) {
            throw new IllegalArgumentException("Jumlah harus > 0 dan total harga tidak boleh negatif.");
        }
        penjualanDao.ubah(penjualan);
    }

    public void hapus(int penjualanId) throws SQLException {
        penjualanDao.hapus(penjualanId);
    }
}