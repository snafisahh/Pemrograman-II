package com.example.praktikum7.controller;

import com.example.praktikum7.dao.BukuDAO;
import com.example.praktikum7.model.Buku;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class BukuController {

    @FXML
    private TextField txtJudul;

    @FXML
    private TextField txtPenulis;

    @FXML
    private TextField txtHarga;

    @FXML
    private TextField txtStok;

    @FXML
    private TableView<Buku> tabelBuku;

    @FXML
    private TableColumn<Buku, Integer> colId;

    @FXML
    private TableColumn<Buku, String> colJudul;

    @FXML
    private TableColumn<Buku, String> colPenulis;

    @FXML
    private TableColumn<Buku, Double> colHarga;

    @FXML
    private TableColumn<Buku, Integer> colStok;

    private final BukuDAO dao = new BukuDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("buku_id"));
        colJudul.setCellValueFactory(new PropertyValueFactory<>("judul"));
        colPenulis.setCellValueFactory(new PropertyValueFactory<>("penulis"));
        colHarga.setCellValueFactory(new PropertyValueFactory<>("harga"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stok"));

        tampilData();

        tabelBuku.setOnMouseClicked(event -> {
            Buku buku = tabelBuku.getSelectionModel().getSelectedItem();
            if (buku != null) {
                txtJudul.setText(buku.getJudul());
                txtPenulis.setText(buku.getPenulis());
                txtHarga.setText(String.valueOf(buku.getHarga()));
                txtStok.setText(String.valueOf(buku.getStok()));
            }
        });
    }

    private void tampilData() {
        ObservableList<Buku> data = dao.getAll();
        tabelBuku.setItems(data);
    }

    @FXML
    private void tambahData() {
        if (txtJudul.getText().isBlank() || txtPenulis.getText().isBlank()
                || txtHarga.getText().isBlank() || txtStok.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        try {
            Buku buku = new Buku(
                    0,
                    txtJudul.getText(),
                    txtPenulis.getText(),
                    Double.parseDouble(txtHarga.getText()),
                    Integer.parseInt(txtStok.getText())
            );

            if (dao.insert(buku)) {
                tampilPesan("Data buku berhasil ditambahkan!");
                tampilData();
                bersihkanForm();
            } else {
                tampilPesan("Gagal menambahkan data buku!");
            }
        } catch (NumberFormatException e) {
            tampilPesan("Harga dan stok harus berupa angka!");
        }
    }

    @FXML
    private void ubahData() {
        Buku pilih = tabelBuku.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih buku yang ingin diubah!");
            return;
        }

        if (txtJudul.getText().isBlank() || txtPenulis.getText().isBlank()
                || txtHarga.getText().isBlank() || txtStok.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        try {
            Buku buku = new Buku(
                    pilih.getBuku_id(),
                    txtJudul.getText(),
                    txtPenulis.getText(),
                    Double.parseDouble(txtHarga.getText()),
                    Integer.parseInt(txtStok.getText())
            );

            if (dao.update(buku)) {
                tampilPesan("Data buku berhasil diubah!");
                tampilData();
                bersihkanForm();
            } else {
                tampilPesan("Gagal mengubah data buku!");
            }
        } catch (NumberFormatException e) {
            tampilPesan("Harga dan stok harus berupa angka!");
        }
    }

    @FXML
    private void hapusData() {
        Buku pilih = tabelBuku.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih buku yang ingin dihapus!");
            return;
        }

        if (dao.delete(pilih.getBuku_id())) {
            tampilPesan("Data buku berhasil dihapus!");
            tampilData();
            bersihkanForm();
        } else {
            tampilPesan("Gagal menghapus data buku!");
        }
    }

    private void bersihkanForm() {
        txtJudul.clear();
        txtPenulis.clear();
        txtHarga.clear();
        txtStok.clear();
        tabelBuku.getSelectionModel().clearSelection();
    }

    private void tampilPesan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}