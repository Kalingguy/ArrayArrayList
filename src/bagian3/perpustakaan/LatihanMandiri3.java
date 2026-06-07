/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian3.perpustakaan;

/**
 *
 * @author HP
 */
public class LatihanMandiri3 {
        public static void main(String[] args) {

        LatihanMandiri2 perpustakaan = new LatihanMandiri2();

        LatihanMandiri1 b1 = new LatihanMandiri1("Laskar Pelangi", "Andrea Hirata", 2005);
        LatihanMandiri1 b2 = new LatihanMandiri1("Sang Pemimpi", "Andrea Hirata", 2006);
        LatihanMandiri1 b3 = new LatihanMandiri1("Bumi", "Tere Liye", 2014);

        perpustakaan.tambahBuku(b1);
        perpustakaan.tambahBuku(b2);
        perpustakaan.tambahBuku(b3);

        perpustakaan.pinjamBuku("Laskar Pelangi");

        System.out.println("Setelah dipinjam:");
        perpustakaan.tampilkanBuku();

        perpustakaan.kembalikanBuku("Laskar Pelangi");

        System.out.println("\nSetelah dikembalikan:");
        perpustakaan.tampilkanBuku();

        System.out.println();
        perpustakaan.cariPenulis("Andrea Hirata");
    }
}
