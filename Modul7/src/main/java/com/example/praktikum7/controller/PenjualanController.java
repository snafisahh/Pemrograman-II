package com.example.praktikum7.controller;

import com.example.praktikum7.dao.PenjualanDAO;
import com.example.praktikum7.model.Penjualan;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PenjualanController {

    @FXML
    private TextField txtJumlah;

    @FXML
    private TextField txtTotalHarga;

    @FXML
    private DatePicker dpTanggal;

    @FXML
    private TextField txtPelangganId;

    @FXML
    private TextField txtBukuId;

    @FXML
    private TableView<Penjualan> tabelPenjualan;

    @FXML
    private TableColumn<Penjualan, Integer> colId;

    @FXML
    private TableColumn<Penjualan, Integer> colJumlah;

    @FXML
    private TableColumn<Penjualan, Double> colTotalHarga;

    @FXML
    private TableColumn<Penjualan, LocalDate> colTanggal;

    @FXML
    private TableColumn<Penjualan, Integer> colPelangganId;

    @FXML
    private TableColumn<Penjualan, Integer> colBukuId;

    private final PenjualanDAO dao = new PenjualanDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("penjualan_id"));
        colJumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        colTotalHarga.setCellValueFactory(new PropertyValueFactory<>("total_harga"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colPelangganId.setCellValueFactory(new PropertyValueFactory<>("pelanggan_id"));
        colBukuId.setCellValueFactory(new PropertyValueFactory<>("buku_id"));

        tampilData();

        tabelPenjualan.setOnMouseClicked(event -> {
            Penjualan p = tabelPenjualan.getSelectionModel().getSelectedItem();
            if (p != null) {
                txtJumlah.setText(String.valueOf(p.getJumlah()));
                txtTotalHarga.setText(String.valueOf(p.getTotal_harga()));
                dpTanggal.setValue(p.getTanggal());
                txtPelangganId.setText(String.valueOf(p.getPelanggan_id()));
                txtBukuId.setText(String.valueOf(p.getBuku_id()));
            }
        });
    }

    private void tampilData() {
        ObservableList<Penjualan> data = dao.getAll();
        tabelPenjualan.setItems(data);
    }

    @FXML
    private void tambahData() {
        if (txtJumlah.getText().isBlank() || txtTotalHarga.getText().isBlank()
                || dpTanggal.getValue() == null || txtPelangganId.getText().isBlank()
                || txtBukuId.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(txtJumlah.getText());
            double totalHarga = Double.parseDouble(txtTotalHarga.getText());
            int pelangganId = Integer.parseInt(txtPelangganId.getText());
            int bukuId = Integer.parseInt(txtBukuId.getText());

            if (jumlah <= 0) {
                tampilPesan("Jumlah harus lebih dari 0!");
                return;
            }

            Penjualan p = new Penjualan(0, jumlah, totalHarga, dpTanggal.getValue(), pelangganId, bukuId);

            if (dao.insert(p)) {
                tampilPesan("Data penjualan berhasil ditambahkan!");
                tampilData();
                bersihkanForm();
            } else {
                tampilPesan("Gagal menambahkan data! Cek ID Pelanggan dan ID Buku.");
            }
        } catch (NumberFormatException e) {
            tampilPesan("Jumlah, harga, dan ID harus berupa angka!");
        }
    }

    @FXML
    private void ubahData() {
        Penjualan pilih = tabelPenjualan.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih data yang ingin diubah!");
            return;
        }

        if (txtJumlah.getText().isBlank() || txtTotalHarga.getText().isBlank()
                || dpTanggal.getValue() == null || txtPelangganId.getText().isBlank()
                || txtBukuId.getText().isBlank()) {
            tampilPesan("Semua data harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(txtJumlah.getText());
            double totalHarga = Double.parseDouble(txtTotalHarga.getText());
            int pelangganId = Integer.parseInt(txtPelangganId.getText());
            int bukuId = Integer.parseInt(txtBukuId.getText());

            if (jumlah <= 0) {
                tampilPesan("Jumlah harus lebih dari 0!");
                return;
            }

            Penjualan p = new Penjualan(
                    pilih.getPenjualan_id(),
                    jumlah,
                    totalHarga,
                    dpTanggal.getValue(),
                    pelangganId,
                    bukuId
            );

            if (dao.update(p)) {
                tampilPesan("Data penjualan berhasil diubah!");
                tampilData();
                bersihkanForm();
            } else {
                tampilPesan("Gagal mengubah data! Cek ID Pelanggan dan ID Buku.");
            }
        } catch (NumberFormatException e) {
            tampilPesan("Jumlah, harga, dan ID harus berupa angka!");
        }
    }

    @FXML
    private void hapusData() {
        Penjualan pilih = tabelPenjualan.getSelectionModel().getSelectedItem();
        if (pilih == null) {
            tampilPesan("Pilih data yang ingin dihapus!");
            return;
        }

        if (dao.delete(pilih.getPenjualan_id())) {
            tampilPesan("Data penjualan berhasil dihapus!");
            tampilData();
            bersihkanForm();
        } else {
            tampilPesan("Gagal menghapus data penjualan!");
        }
    }

    private void bersihkanForm() {
        txtJumlah.clear();
        txtTotalHarga.clear();
        dpTanggal.setValue(null);
        txtPelangganId.clear();
        txtBukuId.clear();
        tabelPenjualan.getSelectionModel().clearSelection();
    }

    private void tampilPesan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}