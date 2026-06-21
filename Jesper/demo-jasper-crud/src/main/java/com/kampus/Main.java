package com.kampus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

public class Main {

    // 1. DIUBAH: Mengarah ke database kursus_online_db
    static final String URL = "jdbc:mysql://localhost:3306/kursus_online_db";
    static final String USER = "root";
    static final String PASSWORD = "";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try {

            System.out.println("=== PROGRAM REPORT KURSUS ONLINE ===");

            readData();

            cetakPdf();

            System.out.println("\nProgram selesai.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void readData() throws Exception {

        Connection conn = getConnection();
        Statement stmt = conn.createStatement();

        // 2. DIUBAH: Mengambil data dari tabel kursus dan instruktur sesuai relasi database
        String sql = "SELECT k.idKursus, k.namaKursus, i.nama AS nama_instruktur " +
                     "FROM kursus k " +
                     "LEFT JOIN instruktur i ON k.idInstruktur = i.idInstruktur";

        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nREAD: Data Kursus");
        System.out.println("-----------------------------------------------------------------");

        while (rs.next()) {
            String instruktur = rs.getString("nama_instruktur");
            if (instruktur == null) {
                instruktur = "Belum Ada Instruktur";
            }
            
            System.out.println(
                    rs.getInt("idKursus") + " | "
                            + rs.getString("namaKursus") + " | "
                            + instruktur);
        }

        conn.close();
    }

    public static void cetakPdf() throws Exception {

        Connection conn = getConnection();

        // Membaca file jrxml yang sudah kita perbarui sebelumnya
        JasperReport report = JasperCompileManager.compileReport(
                Main.class.getClassLoader()
                        .getResourceAsStream("laporan_kursus.jrxml"));

        JasperPrint print = JasperFillManager.fillReport(
                report,
                null,
                conn);

        // 3. DIUBAH: Nama file PDF output disesuaikan agar lebih relevan
        JasperExportManager.exportReportToPdfFile(
                print,
                "laporan_kursus_online.pdf");

        System.out.println("\nREPORT: PDF berhasil dibuat.");
        System.out.println("Nama file: laporan_kursus_online.pdf");

        conn.close();
    }
}