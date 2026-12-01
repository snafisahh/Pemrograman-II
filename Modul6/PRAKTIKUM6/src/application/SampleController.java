package application;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class SampleController implements Initializable {
    @FXML
    private TableView<Mahasiswa> tblMhs;
    @FXML
    private TableColumn<Mahasiswa, String> colNama;
    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    private ObservableList<Mahasiswa> list;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));

        List<Mahasiswa> daftar = List.of(
            new Mahasiswa(1, "John", "101"),
            new Mahasiswa(2, "Jane", "102"),
            new Mahasiswa(3, "Jono", "103"),
            new Mahasiswa(4, "Agus", "104"),
            new Mahasiswa(5, "Budi", "105"),
            new Mahasiswa(6, "Citra", "106"),
            new Mahasiswa(7, "Doni", "107"),
            new Mahasiswa(8, "Eka", "108"),
            new Mahasiswa(9, "Rina", "109"),
            new Mahasiswa(10, "Maya", "110")
        );

        list = FXCollections.observableArrayList(daftar);
        tblMhs.setItems(list);
    }
}