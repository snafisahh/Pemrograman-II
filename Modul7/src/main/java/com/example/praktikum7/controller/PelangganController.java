package com.example.praktikum7.controller;

import com.example.praktikum7.dao.PelangganDAO;
import com.example.praktikum7.model.Pelanggan;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PelangganController {

    @FXML
    private TextField txtNama;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtTelepon;

    @FXML
    private TableView<Pelanggan> tabelPelanggan;

    @FXML
    private TableColumn<Pelanggan, Integer> colId;

    @FXML
    private TableColumn<Pelanggan, String> colNama;

    @FXML
    private TableColumn<Pelanggan, String> colEmail;

    @FXML
    private TableColumn<Pelanggan, String> colTelepon;

    private final PelangganDAO dao = new PelangganDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("pelanggan_id"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelepon.setCellValueFactory(new PropertyValueFactory<>("telepon"));

        tampilData();

        tabelPelanggan.setOnMouseClicked(event -> {
            Pelanggan p = tabelPelanggan.getSelectionModel().getSelectedItem();
            if (p != null) {
                txtNama.setText(p.getNama());
                txtEmail.setText(p.getEmail());
                txtTelepon.setText(p.getTelepon());
            }
        });
    }

    private void tampilData() {
        ObservableList<Pelanggan> data = dao.getAll();
        tabelPelanggan.setItems(data);
    }

    @FXML
    private void tambahData() {
        if (txtNama.getText().isBlank() || txtEmail.getText().isBlank() || txtTelepon.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        Pelanggan p = new Pelanggan(
                0,
                txtNama.getText(),
                txtEmail.getText(),
                txtTelepon.getText()
        );

        if (dao.insert(p)) {
            tampilPesan("Data berhasil ditambahkan!");
            tampilData();
            bersihkanForm();
        } else {
            tampilPesan("Gagal menambahkan data!");
        }
    }

    @FXML
    private void ubahData() {
        Pelanggan pilih = tabelPelanggan.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih data yang ingin diubah!");
            return;
        }

        if (txtNama.getText().isBlank() || txtEmail.getText().isBlank() || txtTelepon.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        Pelanggan p = new Pelanggan(
                pilih.getPelanggan_id(),
                txtNama.getText(),
                txtEmail.getText(),
                txtTelepon.getText()
        );

        if (dao.update(p)) {
            tampilPesan("Data berhasil diubah!");
            tampilData();
            bersihkanForm();
        } else {
            tampilPesan("Gagal mengubah data!");
        }
    }

    @FXML
    private void hapusData() {
        Pelanggan pilih = tabelPelanggan.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih data yang ingin dihapus!");
            return;
        }

        if (dao.delete(pilih.getPelanggan_id())) {
            tampilPesan("Data berhasil dihapus!");
            tampilData();
            bersihkanForm();
        } else {
            tampilPesan("Gagal menghapus data!");
        }
    }

    private void bersihkanForm() {
        txtNama.clear();
        txtEmail.clear();
        txtTelepon.clear();
        tabelPelanggan.getSelectionModel().clearSelection();
    }

    private void tampilPesan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}