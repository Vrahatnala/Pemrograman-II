package dao;

import javafx.collections.ObservableList;
import model.Pelanggan;

import java.sql.SQLException;

public interface PelangganDao {
    ObservableList<Pelanggan> ambilSemua() throws SQLException;
    void tambah(Pelanggan pelanggan) throws SQLException;
    void ubah(Pelanggan pelanggan) throws SQLException;
    void hapus(int pelangganId) throws SQLException;
}