/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian3.perpustakaan;

/**
 *
 * @author HP
 */

import java.util.ArrayList;

public class LatihanMandiri2 {
    private ArrayList<LatihanMandiri1> daftarBuku = new ArrayList<>();

    public void tambahBuku(LatihanMandiri1 buku) {
        daftarBuku.add(buku);
    }

    public void pinjamBuku(String judul) {
        for (LatihanMandiri1 buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) {
                buku.pinjam();
            }
        }
    }

    public void kembalikanBuku(String judul) {
        for (LatihanMandiri1 buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) {
                buku.kembalikan();
            }
        }
    }

    public void cariPenulis(String penulis) {
        System.out.println("Buku karya " + penulis + ":");
        for (LatihanMandiri1 buku : daftarBuku) {
            if (buku.getPenulis().equalsIgnoreCase(penulis)) {
                buku.info();
            }
        }
    }

    public void tampilkanBuku() {
        for (LatihanMandiri1 buku : daftarBuku) {
            buku.info();
        }
    }
}