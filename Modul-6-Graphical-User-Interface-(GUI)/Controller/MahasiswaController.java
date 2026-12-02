package Controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import Model.Mahasiswa;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MahasiswaController implements Initializable {

    @FXML
    private TableView<Mahasiswa> tabelMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNim;

    @FXML
    private TableColumn<Mahasiswa, String> kolomNama;

    private ObservableList<Mahasiswa> list;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        List<Mahasiswa> members = List.of(
            new Mahasiswa(1, "Fatih", "1313"),
            new Mahasiswa(2, "Hitaf", "3131"),
            new Mahasiswa(3, "Alfayruz", "1111"),
            new Mahasiswa(4, "Zuryafla", "2222"),
            new Mahasiswa(5, "Gajahmada", "202020"),
            new Mahasiswa(6, "Wuruk", "101010"),
            new Mahasiswa(7, "Arjuna", "000000"),
            new Mahasiswa(8, "Srikandhi", "333333"),
            new Mahasiswa(9, "Rahwana", "909090"),
            new Mahasiswa(10, "Shinta", "888")
        );

        list = FXCollections.observableArrayList(members);

        kolomNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        kolomNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        tabelMahasiswa.setItems(list);
    }
}