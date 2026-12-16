package dao;

import javafx.collections.ObservableList;
import model.Penjualan;

import java.sql.SQLException;

public interface PenjualanDao {
    ObservableList<Penjualan> ambilSemua() throws SQLException;
    void tambah(Penjualan penjualan) throws SQLException;
    void ubah(Penjualan penjualan) throws SQLException;
    void hapus(int penjualanId) throws SQLException;
}