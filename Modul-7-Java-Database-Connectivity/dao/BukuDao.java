package dao;

import javafx.collections.ObservableList;
import model.Buku;

import java.sql.SQLException;

public interface BukuDao {
    ObservableList<Buku> ambilSemua() throws SQLException;
    Buku cariById(int bukuId) throws SQLException;
    void tambah(Buku buku) throws SQLException;
    void ubah(Buku buku) throws SQLException;
    void hapus(int bukuId) throws SQLException;
}