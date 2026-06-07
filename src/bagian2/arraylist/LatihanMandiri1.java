/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian2.arraylist;

/**
 *
 * @author HP
 */

import java.util.ArrayList;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        ArrayList<String> daftarBelanja = new ArrayList<>();

        daftarBelanja.add("Beras");
        daftarBelanja.add("Gula");
        daftarBelanja.add("Minyak");
        daftarBelanja.add("Telur");

        daftarBelanja.remove(1);

        System.out.println("Isi daftar belanja:");
        for (String item : daftarBelanja) {
            System.out.println(item);
        }

        System.out.println("Jumlah akhir: " + daftarBelanja.size());
    }
}
