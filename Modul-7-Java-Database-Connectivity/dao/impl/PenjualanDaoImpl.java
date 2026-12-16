package dao.impl;

import dao.PenjualanDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Penjualan;
import util.DatabaseHelper;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PenjualanDaoImpl implements PenjualanDao {

    @Override
    public ObservableList<Penjualan> ambilSemua() throws SQLException {
        ObservableList<Penjualan> hasil = FXCollections.observableArrayList();
        String sql = "SELECT penjualan_id, jumlah, total_harga, tanggal, pelanggan_id, buku_id " +
                "FROM penjualan ORDER BY penjualan_id";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Date sqlDate = rs.getDate("tanggal");
                hasil.add(new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getLong("total_harga"),
                        sqlDate != null ? sqlDate.toLocalDate() : null,
                        rs.getInt("pelanggan_id"),
                        rs.getInt("buku_id")
                ));
            }
        }
        return hasil;
    }

    @Override
    public void tambah(Penjualan penjualan) throws SQLException {
        String sql = "INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penjualan.getJumlah());
            ps.setLong(2, penjualan.getTotalHarga());
            ps.setDate(3, Date.valueOf(penjualan.getTanggal()));
            ps.setInt(4, penjualan.getPelangganId());
            ps.setInt(5, penjualan.getBukuId());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Penjualan penjualan) throws SQLException {
        String sql = "UPDATE penjualan SET jumlah = ?, total_harga = ?, tanggal = ?, pelanggan_id = ?, buku_id = ? " +
                "WHERE penjualan_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penjualan.getJumlah());
            ps.setLong(2, penjualan.getTotalHarga());
            ps.setDate(3, Date.valueOf(penjualan.getTanggal()));
            ps.setInt(4, penjualan.getPelangganId());
            ps.setInt(5, penjualan.getBukuId());
            ps.setInt(6, penjualan.getPenjualanId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int penjualanId) throws SQLException {
        String sql = "DELETE FROM penjualan WHERE penjualan_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penjualanId);
            ps.executeUpdate();
        }
    }
}