package com.example.praktikum7.dao;

import com.example.praktikum7.database.DatabaseConnection;
import com.example.praktikum7.model.Penjualan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PenjualanDAO {

    public ObservableList<Penjualan> getAll() {
        ObservableList<Penjualan> daftarPenjualan = FXCollections.observableArrayList();
        String sql = "SELECT * FROM penjualan";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Penjualan penjualan = new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getDouble("total_harga"),
                        rs.getDate("tanggal").toLocalDate(),
                        rs.getInt("pelanggan_id"),
                        rs.getInt("buku_id")
                );
                daftarPenjualan.add(penjualan);
            }
        } catch (SQLException e) {
            System.out.println("Gagal mengambil data: " + e.getMessage());
        }

        return daftarPenjualan;
    }

    public boolean insert(Penjualan penjualan) {
        String sql = "INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penjualan.getJumlah());
            ps.setDouble(2, penjualan.getTotal_harga());
            ps.setDate(3, Date.valueOf(penjualan.getTanggal()));
            ps.setInt(4, penjualan.getPelanggan_id());
            ps.setInt(5, penjualan.getBuku_id());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal menambahkan data: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Penjualan penjualan) {
        String sql = "UPDATE penjualan SET jumlah = ?, total_harga = ?, tanggal = ?, pelanggan_id = ?, buku_id = ? WHERE penjualan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penjualan.getJumlah());
            ps.setDouble(2, penjualan.getTotal_harga());
            ps.setDate(3, Date.valueOf(penjualan.getTanggal()));
            ps.setInt(4, penjualan.getPelanggan_id());
            ps.setInt(5, penjualan.getBuku_id());
            ps.setInt(6, penjualan.getPenjualan_id());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal mengubah data: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM penjualan WHERE penjualan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal menghapus data: " + e.getMessage());
            return false;
        }
    }
}