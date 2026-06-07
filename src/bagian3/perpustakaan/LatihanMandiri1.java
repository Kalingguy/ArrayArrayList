/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian3.perpustakaan;

/**
 *
 * @author HP
 */
public class LatihanMandiri1 {
    private String judul;
    private String penulis;
    private int tahunTerbit;
    private boolean dipinjam;

    public LatihanMandiri1(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.dipinjam = false;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public boolean isDipinjam() {
        return dipinjam;
    }

    public void pinjam() {
        dipinjam = true;
    }

    public void kembalikan() {
        dipinjam = false;
    }

    public void info() {
        System.out.println("Judul: " + judul +
                ", Penulis: " + penulis +
                ", Tahun Terbit: " + tahunTerbit +
                ", Dipinjam: " + dipinjam);
    }
}
