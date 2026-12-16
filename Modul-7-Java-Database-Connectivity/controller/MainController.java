package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Buku;
import model.Pelanggan;
import model.Penjualan;
import service.BukuService;
import service.PelangganService;
import service.PenjualanService;

import java.sql.SQLException;
import java.time.LocalDate;

public class MainController {

    //Pelanggn
    @FXML private TextField txtNamaPelanggan;
    @FXML private TextField txtEmailPelanggan;
    @FXML private TextField txtTeleponPelanggan;
    @FXML private TableView<Pelanggan> tablePelanggan;
    @FXML private TableColumn<Pelanggan, Integer> colPelangganId;
    @FXML private TableColumn<Pelanggan, String> colNamaPelanggan;
    @FXML private TableColumn<Pelanggan, String> colEmailPelanggan;
    @FXML private TableColumn<Pelanggan, String> colTeleponPelanggan;

    private final PelangganService pelangganService = new PelangganService();
    private Pelanggan pelangganTerpilih;

    //Buku
    @FXML private TextField txtJudulBuku;
    @FXML private TextField txtPenulisBuku;
    @FXML private TextField txtHargaBuku;
    @FXML private TextField txtStokBuku;
    @FXML private TableView<Buku> tableBuku;
    @FXML private TableColumn<Buku, Integer> colBukuId;
    @FXML private TableColumn<Buku, String> colJudulBuku;
    @FXML private TableColumn<Buku, String> colPenulisBuku;
    @FXML private TableColumn<Buku, Integer> colHargaBuku;
    @FXML private TableColumn<Buku, Integer> colStokBuku;

    private final BukuService bukuService = new BukuService();
    private Buku bukuTerpilih;

    //Penjuakan
    @FXML private TextField txtPelangganIdJual;
    @FXML private TextField txtBukuIdJual;
    @FXML private TextField txtJumlahJual;
    @FXML private TextField txtTotalHargaJual;
    @FXML private DatePicker dpTanggalJual;
    @FXML private TableView<Penjualan> tablePenjualan;
    @FXML private TableColumn<Penjualan, Integer> colPenjualanId;
    @FXML private TableColumn<Penjualan, Integer> colPelangganIdJual;
    @FXML private TableColumn<Penjualan, Integer> colBukuIdJual;
    @FXML private TableColumn<Penjualan, Integer> colJumlahJual;
    @FXML private TableColumn<Penjualan, Long> colTotalHargaJual;
    @FXML private TableColumn<Penjualan, LocalDate> colTanggalJual;

    private final PenjualanService penjualanService = new PenjualanService();
    private Penjualan penjualanTerpilih;

    @FXML
    public void initialize() {
        initPelanggan();
        initBuku();
        initPenjualan();
        muatSemuaData();
    }

    private void initPelanggan() {
        colPelangganId.setCellValueFactory(new PropertyValueFactory<>("pelangganId"));
        colNamaPelanggan.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmailPelanggan.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTeleponPelanggan.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            pelangganTerpilih = newVal;
            if (newVal != null) {
                txtNamaPelanggan.setText(newVal.getNama());
                txtEmailPelanggan.setText(newVal.getEmail());
                txtTeleponPelanggan.setText(newVal.getTelepon());
            }
        });
    }

    private void initBuku() {
        colBukuId.setCellValueFactory(new PropertyValueFactory<>("bukuId"));
        colJudulBuku.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colPenulisBuku.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        colHargaBuku.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colStokBuku.setCellValueFactory(new PropertyValueFactory<>("stok"));

        tableBuku.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            bukuTerpilih = newVal;
            if (newVal != null) {
                txtJudulBuku.setText(newVal.getJudul());
                txtPenulisBuku.setText(newVal.getPenulis());
                txtHargaBuku.setText(String.valueOf(newVal.getHarga()));
                txtStokBuku.setText(String.valueOf(newVal.getStok()));
            }
        });
    }

    private void initPenjualan() {
        colPenjualanId.setCellValueFactory(new PropertyValueFactory<>("penjualanId"));
        colPelangganIdJual.setCellValueFactory(new PropertyValueFactory<>("pelangganId"));
        colBukuIdJual.setCellValueFactory(new PropertyValueFactory<>("bukuId"));
        colJumlahJual.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        colTotalHargaJual.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));
        colTanggalJual.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        dpTanggalJual.setValue(LocalDate.now());

        tablePenjualan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            penjualanTerpilih = newVal;
            if (newVal != null) {
                txtPelangganIdJual.setText(String.valueOf(newVal.getPelangganId()));
                txtBukuIdJual.setText(String.valueOf(newVal.getBukuId()));
                txtJumlahJual.setText(String.valueOf(newVal.getJumlah()));
                txtTotalHargaJual.setText(String.valueOf(newVal.getTotalHarga()));
                dpTanggalJual.setValue(newVal.getTanggal());
            }
        });
    }

    private void muatSemuaData() {
        try {
            tablePelanggan.setItems(pelangganService.ambilSemua());
            tableBuku.setItems(bukuService.ambilSemua());
            tablePenjualan.setItems(penjualanService.ambilSemua());
        } catch (SQLException e) {
            tampilAlert("Gagal memuat data: " + e.getMessage());
        }
    }

    //Aksi pelanggan
    @FXML
    private void tambahPelanggan() {
        try {
            Pelanggan p = new Pelanggan(
                    0,
                    txtNamaPelanggan.getText().trim(),
                    txtEmailPelanggan.getText().trim(),
                    txtTeleponPelanggan.getText().trim()
            );
            pelangganService.tambah(p);
            muatSemuaData();
            bersihkanPelanggan();
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal tambah pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void ubahPelanggan() {
        if (pelangganTerpilih == null) {
            tampilAlert("Pilih dulu data pelanggan di tabel.");
            return;
        }
        try {
            Pelanggan p = new Pelanggan(
                    pelangganTerpilih.getPelangganId(),
                    txtNamaPelanggan.getText().trim(),
                    txtEmailPelanggan.getText().trim(),
                    txtTeleponPelanggan.getText().trim()
            );
            pelangganService.ubah(p);
            muatSemuaData();
            bersihkanPelanggan();
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal ubah pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void hapusPelanggan() {
        if (pelangganTerpilih == null) {
            tampilAlert("Pilih dulu data pelanggan di tabel.");
            return;
        }
        try {
            pelangganService.hapus(pelangganTerpilih.getPelangganId());
            muatSemuaData();
            bersihkanPelanggan();
        } catch (SQLException e) {
            tampilAlert("Gagal hapus pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void bersihkanPelanggan() {
        txtNamaPelanggan.clear();
        txtEmailPelanggan.clear();
        txtTeleponPelanggan.clear();
        pelangganTerpilih = null;
        tablePelanggan.getSelectionModel().clearSelection();
    }

    //aksi buku
    @FXML
    private void tambahBuku() {
        try {
            Buku b = new Buku(
                    0,
                    txtJudulBuku.getText().trim(),
                    txtPenulisBuku.getText().trim(),
                    Integer.parseInt(txtHargaBuku.getText().trim()),
                    Integer.parseInt(txtStokBuku.getText().trim())
            );
            bukuService.tambah(b);
            muatSemuaData();
            bersihkanBuku();
        } catch (NumberFormatException e) {
            tampilAlert("Harga dan stok harus berupa angka.");
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal tambah buku: " + e.getMessage());
        }
    }

    @FXML
    private void ubahBuku() {
        if (bukuTerpilih == null) {
            tampilAlert("Pilih dulu data buku di tabel.");
            return;
        }
        try {
            Buku b = new Buku(
                    bukuTerpilih.getBukuId(),
                    txtJudulBuku.getText().trim(),
                    txtPenulisBuku.getText().trim(),
                    Integer.parseInt(txtHargaBuku.getText().trim()),
                    Integer.parseInt(txtStokBuku.getText().trim())
            );
            bukuService.ubah(b);
            muatSemuaData();
            bersihkanBuku();
        } catch (NumberFormatException e) {
            tampilAlert("Harga dan stok harus berupa angka.");
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal ubah buku: " + e.getMessage());
        }
    }

    @FXML
    private void hapusBuku() {
        if (bukuTerpilih == null) {
            tampilAlert("Pilih dulu data buku di tabel.");
            return;
        }
        try {
            bukuService.hapus(bukuTerpilih.getBukuId());
            muatSemuaData();
            bersihkanBuku();
        } catch (SQLException e) {
            tampilAlert("Gagal hapus buku: " + e.getMessage());
        }
    }

    @FXML
    private void bersihkanBuku() {
        txtJudulBuku.clear();
        txtPenulisBuku.clear();
        txtHargaBuku.clear();
        txtStokBuku.clear();
        bukuTerpilih = null;
        tableBuku.getSelectionModel().clearSelection();
    }

    //aksi penjualan
    @FXML
    private void tambahPenjualan() {
        try {
            int pelangganId = Integer.parseInt(txtPelangganIdJual.getText().trim());
            int bukuId = Integer.parseInt(txtBukuIdJual.getText().trim());
            int jumlah = Integer.parseInt(txtJumlahJual.getText().trim());
            LocalDate tanggal = dpTanggalJual.getValue() != null ? dpTanggalJual.getValue() : LocalDate.now();

            String inputTotal = txtTotalHargaJual.getText().trim();
            boolean hitungOtomatis = inputTotal.isEmpty();
            long totalHarga = hitungOtomatis ? 0L : Long.parseLong(inputTotal);

            Penjualan p = new Penjualan(0, jumlah, totalHarga, tanggal, pelangganId, bukuId);
            penjualanService.tambah(p, hitungOtomatis);
            muatSemuaData();
            bersihkanPenjualan();
        } catch (NumberFormatException e) {
            tampilAlert("ID, jumlah, dan total harga harus berupa angka yang valid.");
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal tambah penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void ubahPenjualan() {
        if (penjualanTerpilih == null) {
            tampilAlert("Pilih dulu data penjualan di tabel.");
            return;
        }
        try {
            int pelangganId = Integer.parseInt(txtPelangganIdJual.getText().trim());
            int bukuId = Integer.parseInt(txtBukuIdJual.getText().trim());
            int jumlah = Integer.parseInt(txtJumlahJual.getText().trim());
            long totalHarga = Long.parseLong(txtTotalHargaJual.getText().trim());
            LocalDate tanggal = dpTanggalJual.getValue() != null ? dpTanggalJual.getValue() : LocalDate.now();

            Penjualan p = new Penjualan(
                    penjualanTerpilih.getPenjualanId(),
                    jumlah,
                    totalHarga,
                    tanggal,
                    pelangganId,
                    bukuId
            );
            penjualanService.ubah(p);
            muatSemuaData();
            bersihkanPenjualan();
        } catch (NumberFormatException e) {
            tampilAlert("ID, jumlah, dan total harga harus berupa angka yang valid.");
        } catch (IllegalArgumentException | SQLException e) {
            tampilAlert("Gagal ubah penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void hapusPenjualan() {
        if (penjualanTerpilih == null) {
            tampilAlert("Pilih dulu data penjualan di tabel.");
            return;
        }
        try {
            penjualanService.hapus(penjualanTerpilih.getPenjualanId());
            muatSemuaData();
            bersihkanPenjualan();
        } catch (SQLException e) {
            tampilAlert("Gagal hapus penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void bersihkanPenjualan() {
        txtPelangganIdJual.clear();
        txtBukuIdJual.clear();
        txtJumlahJual.clear();
        txtTotalHargaJual.clear();
        dpTanggalJual.setValue(LocalDate.now());
        penjualanTerpilih = null;
        tablePenjualan.getSelectionModel().clearSelection();
    }

    private void tampilAlert(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}