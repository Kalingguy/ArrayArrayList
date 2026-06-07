/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author HP
 */
public class MainTugas {
        public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Jaringan Komputer"
        };

        System.out.println("Daftar Mata Kuliah:");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Andi", "231001", 75));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "231002", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "231003", 80));
        kelas.tambahMahasiswa(new Mahasiswa("Dina", "231004", 65));
        kelas.tambahMahasiswa(new Mahasiswa("Eko", "231005", 50));

        System.out.println("\nData Mahasiswa:");
        kelas.tampilkanSemua();

        System.out.println("\nRata-rata Nilai: " + kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus: " + kelas.jumlahLulus());

        kelas.tambahMahasiswa(new Mahasiswa("Farhan", "231006", 90));

        System.out.println("\nSetelah Menambah Mahasiswa Baru");
        System.out.println("Jumlah Data Mahasiswa: " + kelas.jumlahMahasiswa());
    }
}
