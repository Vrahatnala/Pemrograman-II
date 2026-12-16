package dao.impl;

import dao.BukuDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Buku;
import util.DatabaseHelper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BukuDaoImpl implements BukuDao {

    @Override
    public ObservableList<Buku> ambilSemua() throws SQLException {
        ObservableList<Buku> hasil = FXCollections.observableArrayList();
        String sql = "SELECT buku_id, judul, penulis, harga, stok FROM buku ORDER BY buku_id";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(new Buku(
                        rs.getInt("buku_id"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getInt("harga"),
                        rs.getInt("stok")
                ));
            }
        }
        return hasil;
    }

    @Override
    public Buku cariById(int bukuId) throws SQLException {
        String sql = "SELECT buku_id, judul, penulis, harga, stok FROM buku WHERE buku_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bukuId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Buku(
                            rs.getInt("buku_id"),
                            rs.getString("judul"),
                            rs.getString("penulis"),
                            rs.getInt("harga"),
                            rs.getInt("stok")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public void tambah(Buku buku) throws SQLException {
        String sql = "INSERT INTO buku (judul, penulis, harga, stok) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.getJudul());
            ps.setString(2, buku.getPenulis());
            ps.setInt(3, buku.getHarga());
            ps.setInt(4, buku.getStok());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Buku buku) throws SQLException {
        String sql = "UPDATE buku SET judul = ?, penulis = ?, harga = ?, stok = ? WHERE buku_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.getJudul());
            ps.setString(2, buku.getPenulis());
            ps.setInt(3, buku.getHarga());
            ps.setInt(4, buku.getStok());
            ps.setInt(5, buku.getBukuId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int bukuId) throws SQLException {
        String sql = "DELETE FROM buku WHERE buku_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bukuId);
            ps.executeUpdate();
        }
    }
}