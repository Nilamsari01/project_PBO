package com.kampus;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksi {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/kursus_online_db";
        String username = "root";
        String password = "";
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Koneksi berhasil! dan Kamu Berhasil Terhubung ke Database HOREE!!");
            }
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}