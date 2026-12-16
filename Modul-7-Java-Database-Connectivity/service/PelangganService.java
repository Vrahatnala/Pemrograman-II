package service;

import dao.PelangganDao;
import dao.impl.PelangganDaoImpl;
import javafx.collections.ObservableList;
import model.Pelanggan;

import java.sql.SQLException;

public class PelangganService {
    private final PelangganDao pelangganDao = new PelangganDaoImpl();

    public ObservableList<Pelanggan> ambilSemua() throws SQLException {
        return pelangganDao.ambilSemua();
    }

    public void tambah(Pelanggan pelanggan) throws SQLException {
        validasi(pelanggan);
        pelangganDao.tambah(pelanggan);
    }

    public void ubah(Pelanggan pelanggan) throws SQLException {
        validasi(pelanggan);
        pelangganDao.ubah(pelanggan);
    }

    public void hapus(int pelangganId) throws SQLException {
        pelangganDao.hapus(pelangganId);
    }

    private void validasi(Pelanggan pelanggan) {
        if (pelanggan.getNama().isEmpty() || pelanggan.getEmail().isEmpty() || pelanggan.getTelepon().isEmpty()) {
            throw new IllegalArgumentException("Nama, email, dan telepon pelanggan wajib diisi.");
        }
    }
}