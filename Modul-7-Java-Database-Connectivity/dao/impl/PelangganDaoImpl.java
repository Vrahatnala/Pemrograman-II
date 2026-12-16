package dao.impl;

import dao.PelangganDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Pelanggan;
import util.DatabaseHelper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PelangganDaoImpl implements PelangganDao {

    @Override
    public ObservableList<Pelanggan> ambilSemua() throws SQLException {
        ObservableList<Pelanggan> hasil = FXCollections.observableArrayList();
        String sql = "SELECT pelanggan_id, nama, email, telepon FROM pelanggan ORDER BY pelanggan_id";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(new Pelanggan(
                        rs.getInt("pelanggan_id"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("telepon")
                ));
            }
        }
        return hasil;
    }

    @Override
    public void tambah(Pelanggan pelanggan) throws SQLException {
        String sql = "INSERT INTO pelanggan (nama, email, telepon) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNama());
            ps.setString(2, pelanggan.getEmail());
            ps.setString(3, pelanggan.getTelepon());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Pelanggan pelanggan) throws SQLException {
        String sql = "UPDATE pelanggan SET nama = ?, email = ?, telepon = ? WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNama());
            ps.setString(2, pelanggan.getEmail());
            ps.setString(3, pelanggan.getTelepon());
            ps.setInt(4, pelanggan.getPelangganId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(int pelangganId) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pelangganId);
            ps.executeUpdate();
        }
    }
}